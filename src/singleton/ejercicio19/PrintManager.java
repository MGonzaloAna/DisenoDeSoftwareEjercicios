package singleton.ejercicio19;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Gestor de impresion administrativa.
 *
 * Dos problemas distintos de concurrencia, dos soluciones distintas:
 *  1) CREAR la instancia una sola vez  -> Initialization-on-demand holder (lo garantiza la JVM).
 *  2) OPERAR sobre su estado compartido -> candados explicitos:
 *       'candado'   protege la cola (encolar / sacar).
 *       'impresora' garantiza una sola impresion a la vez y protege la lista de procesados.
 *     Orden de adquisicion fijo: impresora -> candado.
 */
public final class PrintManager {

    private static final class Holder {
        private static final PrintManager INSTANCE = new PrintManager();
    }

    private final Deque<PrintDocument> cola = new ArrayDeque<>();
    private final List<PrintDocument> procesados = new ArrayList<>();   // protegida por 'impresora'
    private final ReentrantLock candado = new ReentrantLock();
    private final ReentrantLock impresora = new ReentrantLock();
    private int siguienteId = 1;

    private PrintManager() { }

    public static PrintManager getInstance() {
        return Holder.INSTANCE;
    }

    public PrintDocument encolar(String nombre, Sector sector, int paginas) {
        if (nombre == null || nombre.isBlank() || sector == null || paginas <= 0) {
            throw new IllegalArgumentException("Nombre, sector y paginas (>0) son obligatorios");
        }
        candado.lock();
        try {
            PrintDocument d = new PrintDocument(String.format("DOC-%03d", siguienteId++), nombre, sector, paginas);
            cola.addLast(d);
            return d;
        } finally {
            candado.unlock();
        }
    }

    /** Saca el siguiente documento (una sola vez), lo "imprime" y lo anota como procesado. */
    public Optional<PrintDocument> procesarSiguiente() {
        impresora.lock();
        try {
            PrintDocument d;
            candado.lock();
            try {
                d = cola.pollFirst();
            } finally {
                candado.unlock();
            }
            if (d == null) return Optional.empty();

            System.out.printf("[Impresora] %s '%s' (%s, %d pag.)%n", d.id(), d.nombre(), d.sector(), d.paginas());
            Thread.sleep(5);                      // simulacion: solo mensajes, sin impresora real
            procesados.add(d);
            return Optional.of(d);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return Optional.empty();
        } finally {
            impresora.unlock();
        }
    }

    public int pendientes() {
        candado.lock();
        try {
            return cola.size();
        } finally {
            candado.unlock();
        }
    }

    public List<PrintDocument> procesados() {
        impresora.lock();
        try {
            return List.copyOf(procesados);
        } finally {
            impresora.unlock();
        }
    }

    /** Informe consolidado de los trabajos procesados. */
    public String informe() {
        List<PrintDocument> lista = procesados();
        Map<Sector, int[]> porSector = new EnumMap<>(Sector.class);   // [documentos, paginas]
        int paginas = 0;
        for (PrintDocument d : lista) {
            int[] acc = porSector.computeIfAbsent(d.sector(), s -> new int[2]);
            acc[0]++;
            acc[1] += d.paginas();
            paginas += d.paginas();
        }
        StringBuilder sb = new StringBuilder("=== INFORME DE IMPRESION ===\n");
        sb.append("Documentos procesados: ").append(lista.size()).append(" | Paginas totales: ").append(paginas).append('\n');
        porSector.forEach((s, acc) -> sb.append(String.format("  %-12s %2d documentos, %3d paginas%n", s, acc[0], acc[1])));
        if (!lista.isEmpty()) {
            sb.append("Primero: ").append(lista.get(0).id()).append(" | Ultimo: ").append(lista.get(lista.size() - 1).id());
        }
        return sb.toString();
    }
}
