package singleton.ejercicio14;

import java.time.LocalDate;

/** Un mostrador de atencion. Ambos mostradores comparten el mismo LoanManager. */
public class Mostrador {
    private final String nombre;
    private final LoanManager administrador = LoanManager.getInstance();

    public Mostrador(String nombre) {
        this.nombre = nombre;
    }

    public boolean prestar(String ejemplarId, String socioId, LocalDate fecha) {
        boolean ok = administrador.prestar(ejemplarId, socioId, fecha);
        System.out.printf("[%s] Prestar %s al socio %s -> %s%n", nombre, ejemplarId, socioId,
                ok ? "OK" : "RECHAZADO (ya prestado)");
        return ok;
    }

    public boolean devolver(String ejemplarId) {
        boolean ok = administrador.devolver(ejemplarId);
        System.out.printf("[%s] Devolver %s -> %s%n", nombre, ejemplarId,
                ok ? "OK" : "RECHAZADO (no tenia prestamo activo)");
        return ok;
    }

    public LoanManager getAdministrador() { return administrador; }
}
