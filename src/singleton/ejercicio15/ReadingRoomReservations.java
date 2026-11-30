package singleton.ejercicio15;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Gestor de reservas de la sala de lectura (10 lugares, una franja horaria).
 * - Creacion segura ante concurrencia: Initialization-on-demand holder.
 * - Operaciones atomicas: comprobar + registrar ocurren dentro del mismo candado.
 * - Los lugares disponibles se DERIVAN del tamano del conjunto: nunca pueden ser negativos.
 */
public final class ReadingRoomReservations {

    public static final int CAPACIDAD = 10;

    public enum Resultado { CONFIRMADA, DUPLICADA, SIN_LUGAR }

    private static final class Holder {
        private static final ReadingRoomReservations INSTANCE = new ReadingRoomReservations();
    }

    private final Set<String> reservas = new LinkedHashSet<>();
    private final ReentrantLock candado = new ReentrantLock();

    private ReadingRoomReservations() { }

    public static ReadingRoomReservations getInstance() {
        return Holder.INSTANCE;
    }

    public Resultado reservar(String socioId) {
        if (socioId == null || socioId.isBlank()) throw new IllegalArgumentException("Socio obligatorio");
        candado.lock();
        try {
            if (reservas.contains(socioId)) return Resultado.DUPLICADA;
            if (reservas.size() >= CAPACIDAD) return Resultado.SIN_LUGAR;
            reservas.add(socioId);
            return Resultado.CONFIRMADA;
        } finally {
            candado.unlock();
        }
    }

    /** Devuelve false si el socio no tenia reserva (los lugares no cambian). */
    public boolean cancelar(String socioId) {
        candado.lock();
        try {
            return reservas.remove(socioId);
        } finally {
            candado.unlock();
        }
    }

    public int lugaresDisponibles() {
        candado.lock();
        try {
            return CAPACIDAD - reservas.size();
        } finally {
            candado.unlock();
        }
    }

    public List<String> reservasActivas() {
        candado.lock();
        try {
            return List.copyOf(reservas);
        } finally {
            candado.unlock();
        }
    }
}
