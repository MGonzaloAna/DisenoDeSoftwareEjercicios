package singleton.ejercicio20;

import java.time.LocalTime;

/** Vista de un horario de la agenda: libre (paciente == null) u ocupado. */
public record Turno(LocalTime hora, String paciente) {
    public String estado() {
        return paciente == null ? "LIBRE" : paciente;
    }
}
