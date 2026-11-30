package singleton.ejercicio12;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Registro central de actividades. Singleton con estado de instancia
 * (no es una clase de solo miembros estaticos).
 */
public final class ActivityLog {

    private static final class Holder {
        private static final ActivityLog INSTANCE = new ActivityLog();
    }

    private final List<Actividad> eventos = new ArrayList<>();   // privada

    private ActivityLog() { }

    public static ActivityLog getInstance() {
        return Holder.INSTANCE;
    }

    public synchronized Actividad registrar(Sector sector, String descripcion) {
        if (sector == null || descripcion == null || descripcion.isBlank()) {
            throw new IllegalArgumentException("Sector y descripcion son obligatorios");
        }
        Actividad a = new Actividad(LocalDateTime.now(), sector, descripcion);
        eventos.add(a);
        return a;
    }

    /** Historial en orden de incorporacion, como copia inmutable. */
    public synchronized List<Actividad> historial() {
        return List.copyOf(eventos);
    }

    public synchronized List<Actividad> porSector(Sector sector) {
        return eventos.stream().filter(a -> a.sector() == sector).toList();
    }

    public synchronized int total() {
        return eventos.size();
    }
}
