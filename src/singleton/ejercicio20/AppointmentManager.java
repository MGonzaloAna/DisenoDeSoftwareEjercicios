package singleton.ejercicio20;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Administrador unico de turnos.
 * Verificar disponibilidad + asignar es UNA sola operacion atomica (bajo el mismo candado),
 * de modo que dos solicitudes simultaneas por el mismo horario nunca pueden ganar las dos.
 */
public final class AppointmentManager {

    public enum Resultado { CONFIRMADO, OCUPADO, HORARIO_INEXISTENTE }

    private static final String LIBRE = "";

    private record Clave(String profesional, LocalDate fecha, LocalTime hora) { }

    private static final class Holder {
        private static final AppointmentManager INSTANCE = new AppointmentManager();
    }

    private final Map<Clave, String> agenda = new HashMap<>();   // clave -> paciente (LIBRE si esta disponible)
    private final ReentrantLock candado = new ReentrantLock();

    private AppointmentManager() { }

    public static AppointmentManager getInstance() {
        return Holder.INSTANCE;
    }

    public void cargarAgenda(String profesional, LocalDate fecha, List<LocalTime> horarios) {
        candado.lock();
        try {
            for (LocalTime h : horarios) agenda.putIfAbsent(new Clave(profesional, fecha, h), LIBRE);
        } finally {
            candado.unlock();
        }
    }

    public Resultado reservar(String paciente, String profesional, LocalDate fecha, LocalTime hora) {
        if (paciente == null || paciente.isBlank()) throw new IllegalArgumentException("Paciente obligatorio");
        Clave clave = new Clave(profesional, fecha, hora);
        candado.lock();
        try {
            String actual = agenda.get(clave);
            if (actual == null) return Resultado.HORARIO_INEXISTENTE;
            if (!actual.equals(LIBRE)) return Resultado.OCUPADO;
            agenda.put(clave, paciente);          // comprobacion y asignacion, juntas
            return Resultado.CONFIRMADO;
        } finally {
            candado.unlock();
        }
    }

    /** false si el turno no existe o ya estaba libre; en ese caso la agenda no cambia. */
    public boolean cancelar(String profesional, LocalDate fecha, LocalTime hora) {
        Clave clave = new Clave(profesional, fecha, hora);
        candado.lock();
        try {
            String actual = agenda.get(clave);
            if (actual == null || actual.equals(LIBRE)) return false;
            agenda.put(clave, LIBRE);
            return true;
        } finally {
            candado.unlock();
        }
    }

    public List<Turno> consultar(String profesional, LocalDate fecha) {
        candado.lock();
        try {
            return agenda.entrySet().stream()
                    .filter(e -> e.getKey().profesional().equals(profesional) && e.getKey().fecha().equals(fecha))
                    .map(e -> new Turno(e.getKey().hora(), e.getValue().equals(LIBRE) ? null : e.getValue()))
                    .sorted(Comparator.comparing(Turno::hora))
                    .toList();
        } finally {
            candado.unlock();
        }
    }
}
