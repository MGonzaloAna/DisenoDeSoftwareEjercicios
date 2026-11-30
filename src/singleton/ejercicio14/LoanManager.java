package singleton.ejercicio14;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Administrador unico de prestamos. Las claves son identificadores de EJEMPLAR fisico
 * (no de titulo): dos copias del mismo libro tienen ids distintos.
 */
public final class LoanManager {

    private static final class Holder {
        private static final LoanManager INSTANCE = new LoanManager();
    }

    private final Map<String, Loan> activos = new LinkedHashMap<>();   // ejemplarId -> prestamo

    private LoanManager() { }

    public static LoanManager getInstance() {
        return Holder.INSTANCE;
    }

    /** Devuelve false si el ejemplar ya esta prestado (el estado no cambia). */
    public synchronized boolean prestar(String ejemplarId, String socioId, LocalDate fecha) {
        if (esVacio(ejemplarId) || esVacio(socioId) || fecha == null) {
            throw new IllegalArgumentException("Ejemplar, socio y fecha son obligatorios");
        }
        if (activos.containsKey(ejemplarId)) return false;
        activos.put(ejemplarId, new Loan(ejemplarId, socioId, fecha));
        return true;
    }

    /** Devuelve false si el ejemplar no tenia prestamo activo (el estado no cambia). */
    public synchronized boolean devolver(String ejemplarId) {
        if (esVacio(ejemplarId)) throw new IllegalArgumentException("El ejemplar es obligatorio");
        return activos.remove(ejemplarId) != null;
    }

    public synchronized boolean estaPrestado(String ejemplarId) {
        return activos.containsKey(ejemplarId);
    }

    public synchronized List<Loan> prestamosActivosDe(String socioId) {
        return activos.values().stream().filter(l -> l.socioId().equals(socioId)).toList();
    }

    public synchronized int totalActivos() {
        return activos.size();
    }

    private static boolean esVacio(String s) {
        return s == null || s.isBlank();
    }
}
