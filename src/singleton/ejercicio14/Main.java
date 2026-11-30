package singleton.ejercicio14;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Mostrador a = new Mostrador("Mostrador A");
        Mostrador b = new Mostrador("Mostrador B");
        LoanManager admin = LoanManager.getInstance();
        LocalDate hoy = LocalDate.of(2026, 11, 29);

        System.out.println("Ambos mostradores usan el mismo administrador: "
                + (a.getAdministrador() == b.getAdministrador()));

        // Dos ejemplares fisicos del mismo titulo: LIB-001-E1 y LIB-001-E2
        System.out.println("\n--- El mismo ejemplar no se puede prestar dos veces ---");
        a.prestar("LIB-001-E1", "SOC-100", hoy);
        b.prestar("LIB-001-E1", "SOC-200", hoy);      // debe ser rechazado
        b.prestar("LIB-001-E2", "SOC-200", hoy);      // otro ejemplar del mismo titulo: permitido
        a.prestar("LIB-002-E1", "SOC-100", hoy);

        System.out.println("\n--- Prestamos activos por socio ---");
        System.out.println("SOC-100: " + admin.prestamosActivosDe("SOC-100"));
        System.out.println("SOC-200: " + admin.prestamosActivosDe("SOC-200"));

        System.out.println("\n--- Devolucion sin prestamo activo (no modifica el estado) ---");
        int antes = admin.totalActivos();
        b.devolver("LIB-003-E1");
        System.out.println("Prestamos activos antes: " + antes + " | despues: " + admin.totalActivos());

        System.out.println("\n--- Devolver habilita de nuevo el ejemplar ---");
        a.devolver("LIB-001-E1");
        System.out.println("LIB-001-E1 prestado? " + admin.estaPrestado("LIB-001-E1"));
        b.prestar("LIB-001-E1", "SOC-200", hoy);
        System.out.println("SOC-200: " + admin.prestamosActivosDe("SOC-200"));
        System.out.println("Total de prestamos activos: " + admin.totalActivos());
    }
}
