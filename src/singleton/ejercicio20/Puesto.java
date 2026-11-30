package singleton.ejercicio20;

import singleton.ejercicio20.AppointmentManager.Resultado;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/** Componente que solicita turnos: recepcion o autoservicio. Ambos comparten el administrador. */
public class Puesto {
    private final String nombre;
    private final AppointmentManager administrador = AppointmentManager.getInstance();

    public Puesto(String nombre) {
        this.nombre = nombre;
    }

    public Resultado solicitar(String paciente, String profesional, LocalDate fecha, LocalTime hora) {
        return administrador.reservar(paciente, profesional, fecha, hora);
    }

    public List<Turno> verAgenda(String profesional, LocalDate fecha) {
        return administrador.consultar(profesional, fecha);
    }

    public String getNombre() { return nombre; }
    public AppointmentManager getAdministrador() { return administrador; }
}
