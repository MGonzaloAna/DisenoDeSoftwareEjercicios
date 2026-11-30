package singleton.ejercicio07;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Optional;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Cola de impresion Singleton. La cola y sus operaciones viven solo aqui.
 * - 'candado' protege la estructura de datos (encolar / desencolar).
 * - 'impresora' garantiza que solo se imprima un documento a la vez.
 * Orden de adquisicion siempre: impresora -> candado (evita interbloqueos).
 */
public final class PrintQueue {

    private static final class Holder {
        private static final PrintQueue INSTANCE = new PrintQueue();
    }

    private final Deque<PrintJob> cola = new ArrayDeque<>();
    private final ReentrantLock candado = new ReentrantLock();
    private final ReentrantLock impresora = new ReentrantLock();
    private long siguienteId = 1;

    private PrintQueue() { }

    public static PrintQueue getInstance() {
        return Holder.INSTANCE;
    }

    /** El id se asigna dentro de la seccion critica: id = orden estricto de llegada. */
    public PrintJob encolar(String archivo, String autor) {
        if (archivo == null || archivo.isBlank() || autor == null || autor.isBlank()) {
            throw new IllegalArgumentException("Archivo y autor son obligatorios");
        }
        candado.lock();
        try {
            PrintJob trabajo = new PrintJob(siguienteId++, archivo, autor);
            cola.addLast(trabajo);
            System.out.printf("[Cola] Recibido #%02d '%s' de %s (pendientes: %d)%n",
                    trabajo.id(), archivo, autor, cola.size());
            return trabajo;
        } finally {
            candado.unlock();
        }
    }

    /** Toma el siguiente trabajo, lo "imprime" y lo elimina de la cola. */
    public Optional<PrintJob> imprimirSiguiente() {
        impresora.lock();
        try {
            PrintJob trabajo;
            candado.lock();
            try {
                trabajo = cola.pollFirst();      // sale de la cola exactamente una vez
            } finally {
                candado.unlock();
            }
            if (trabajo == null) return Optional.empty();

            System.out.printf("[Impresora] Imprimiendo #%02d '%s' (%s)...%n",
                    trabajo.id(), trabajo.archivo(), trabajo.autor());
            Thread.sleep(30);                    // simula la impresion fisica
            return Optional.of(trabajo);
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
}
