package singleton.ejercicio10;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Auditor central: Singleton implementado como ENUM (el mas robusto en Java).
 *  - La JVM garantiza una sola instancia aunque se use reflexion, serializacion o clonacion.
 *  - Toda la secuencia (numero, marca de tiempo, hash, insercion) ocurre bajo un mismo candado,
 *    por lo que el orden cronologico es estricto incluso con muchos hilos.
 *  - Los registros son inmutables y la traza se entrega siempre como copia de solo lectura.
 */
public enum AuditTrail {
    INSTANCE;

    private final ReentrantLock candado = new ReentrantLock();
    private final List<AuditEntry> entradas = new ArrayList<>();
    private String ultimoHash = hashGenesis();
    private Instant ultimaMarca = Instant.EPOCH;

    private static String hashGenesis() {
        return "0".repeat(64);
    }

    public AuditEntry registrar(String sesion, String operador, String accion, String detalle) {
        if (esVacio(sesion) || esVacio(operador) || esVacio(accion)) {
            throw new IllegalArgumentException("Sesion, operador y accion son obligatorios");
        }
        String det = detalle == null ? "" : detalle;
        candado.lock();
        try {
            long secuencia = entradas.size() + 1L;
            Instant ahora = Instant.now();
            if (ahora.isBefore(ultimaMarca)) ahora = ultimaMarca;   // nunca retrocede en el tiempo
            String hash = AuditEntry.calcularHash(secuencia, ahora, sesion, operador, accion, det, ultimoHash);
            AuditEntry entrada = new AuditEntry(secuencia, ahora, sesion, operador, accion, det, ultimoHash, hash);
            entradas.add(entrada);
            ultimoHash = hash;
            ultimaMarca = ahora;
            return entrada;
        } finally {
            candado.unlock();
        }
    }

    public int cantidadRegistros() {
        candado.lock();
        try {
            return entradas.size();
        } finally {
            candado.unlock();
        }
    }

    /** Copia inmutable de la traza completa. */
    public List<AuditEntry> obtenerTraza() {
        candado.lock();
        try {
            return List.copyOf(entradas);
        } finally {
            candado.unlock();
        }
    }

    /** Recalcula la cadena de hashes y confirma que nada fue alterado. */
    public boolean verificarIntegridad() {
        candado.lock();
        try {
            String esperadoAnterior = hashGenesis();
            for (AuditEntry e : entradas) {
                String recalculado = AuditEntry.calcularHash(e.secuencia(), e.marcaTiempo(), e.sesion(),
                        e.operador(), e.accion(), e.detalle(), e.hashAnterior());
                if (!e.hashAnterior().equals(esperadoAnterior) || !e.hash().equals(recalculado)) return false;
                esperadoAnterior = e.hash();
            }
            return true;
        } finally {
            candado.unlock();
        }
    }

    private static boolean esVacio(String s) {
        return s == null || s.isBlank();
    }
}
