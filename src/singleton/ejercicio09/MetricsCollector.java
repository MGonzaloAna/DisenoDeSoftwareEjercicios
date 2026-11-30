package singleton.ejercicio09;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.LongAccumulator;
import java.util.concurrent.atomic.LongAdder;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * Colector de metricas Singleton pensado para alta concurrencia.
 *
 * Sincronizacion optimizada:
 *  - Los contadores usan LongAdder y ConcurrentHashMap: escribir NO bloquea a otros hilos.
 *  - Registrar toma el candado de LECTURA (compartido: muchos hilos a la vez).
 *  - Solo la limpieza automatica y la exportacion toman el candado de ESCRITURA (exclusivo y breve).
 *
 * Control de memoria:
 *  - Las latencias se guardan agregadas (cantidad, suma, min, max), nunca muestra por muestra.
 *  - Limite de metricas distintas: las que sobran se descartan y se cuentan.
 *  - Umbral de operaciones: al alcanzarlo se archiva un resumen y se reinician los acumuladores.
 *  - Solo se conservan los ultimos MAX_ARCHIVADOS resumenes.
 */
public final class MetricsCollector {

    private static final int MAX_ARCHIVADOS = 3;

    private static final class Holder {
        private static final MetricsCollector INSTANCE = new MetricsCollector();
    }

    private static final class Latencia {
        final LongAdder cantidad = new LongAdder();
        final LongAdder suma = new LongAdder();
        final LongAccumulator min = new LongAccumulator(Long::min, Long.MAX_VALUE);
        final LongAccumulator max = new LongAccumulator(Long::max, Long.MIN_VALUE);

        void registrar(long ms) {
            cantidad.increment();
            suma.add(ms);
            min.accumulate(ms);
            max.accumulate(ms);
        }
    }

    private final ConcurrentHashMap<String, LongAdder> contadores = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Latencia> latencias = new ConcurrentHashMap<>();
    private final AtomicLong operaciones = new AtomicLong();
    private final LongAdder descartadas = new LongAdder();
    private final ReentrantReadWriteLock rw = new ReentrantReadWriteLock();
    private final Deque<String> archivados = new ArrayDeque<>();   // protegido por candado de escritura
    private int limpiezas = 0;                                      // protegido por candado de escritura
    private volatile int maxMetricas = 100;
    private volatile long umbralLimpieza = 1_000_000L;

    private MetricsCollector() { }

    public static MetricsCollector getInstance() {
        return Holder.INSTANCE;
    }

    public void configurar(int maxMetricas, long umbralLimpieza) {
        if (maxMetricas < 1 || umbralLimpieza < 1) throw new IllegalArgumentException("Valores invalidos");
        this.maxMetricas = maxMetricas;
        this.umbralLimpieza = umbralLimpieza;
    }

    public void incrementarContador(String nombre) {
        incrementarContador(nombre, 1);
    }

    public void incrementarContador(String nombre, long delta) {
        long ops;
        rw.readLock().lock();
        try {
            LongAdder adder = contadores.get(nombre);
            if (adder == null) {
                if (metricasDistintas() >= maxMetricas) {   // limite aproximado bajo concurrencia
                    descartadas.increment();
                    return;
                }
                adder = contadores.computeIfAbsent(nombre, k -> new LongAdder());
            }
            adder.add(delta);
            ops = operaciones.incrementAndGet();
        } finally {
            rw.readLock().unlock();
        }
        if (ops >= umbralLimpieza) limpiarSiSuperaUmbral();
    }

    public void registrarLatencia(String nombre, long milisegundos) {
        long ops;
        rw.readLock().lock();
        try {
            Latencia lat = latencias.get(nombre);
            if (lat == null) {
                if (metricasDistintas() >= maxMetricas) {
                    descartadas.increment();
                    return;
                }
                lat = latencias.computeIfAbsent(nombre, k -> new Latencia());
            }
            lat.registrar(milisegundos);
            ops = operaciones.incrementAndGet();
        } finally {
            rw.readLock().unlock();
        }
        if (ops >= umbralLimpieza) limpiarSiSuperaUmbral();
    }

    /** Resumen consolidado de todo lo acumulado en la ventana actual. */
    public String exportar() {
        rw.writeLock().lock();   // instantanea consistente: pausa brevemente a los escritores
        try {
            return construirResumen("ACTUAL");
        } finally {
            rw.writeLock().unlock();
        }
    }

    public List<String> getArchivados() {
        rw.writeLock().lock();
        try {
            return List.copyOf(archivados);
        } finally {
            rw.writeLock().unlock();
        }
    }

    public void reiniciar() {
        rw.writeLock().lock();
        try {
            contadores.clear();
            latencias.clear();
            archivados.clear();
            operaciones.set(0);
            descartadas.reset();
            limpiezas = 0;
        } finally {
            rw.writeLock().unlock();
        }
    }

    // --- internos ---

    private int metricasDistintas() {
        return contadores.size() + latencias.size();
    }

    private void limpiarSiSuperaUmbral() {
        rw.writeLock().lock();   // el de lectura ya fue liberado: no se puede "subir" de lectura a escritura
        try {
            if (operaciones.get() >= umbralLimpieza) {   // revalidar: otro hilo pudo limpiar antes
                limpiezas++;
                archivados.addLast(construirResumen("ARCHIVADO #" + limpiezas));
                while (archivados.size() > MAX_ARCHIVADOS) archivados.removeFirst();
                contadores.clear();
                latencias.clear();
                operaciones.set(0);
            }
        } finally {
            rw.writeLock().unlock();
        }
    }

    // Debe llamarse con el candado de escritura tomado.
    private String construirResumen(String titulo) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== METRICAS [").append(titulo).append("] operaciones en ventana: ")
          .append(operaciones.get()).append(" ===\n");
        sb.append("Contadores:\n");
        new TreeMap<>(contadores).forEach((k, v) ->
                sb.append(String.format("  %-14s = %d\n", k, v.sum())));
        sb.append("Latencias (ms):\n");
        new TreeMap<>(latencias).forEach((k, l) -> {
            long n = l.cantidad.sum();
            if (n > 0) {
                sb.append(String.format("  %-14s n=%d prom=%.2f min=%d max=%d\n",
                        k, n, (double) l.suma.sum() / n, l.min.get(), l.max.get()));
            }
        });
        sb.append("Descartadas por limite: ").append(descartadas.sum())
          .append(" | Limpiezas automaticas: ").append(limpiezas);
        return sb.toString();
    }
}
