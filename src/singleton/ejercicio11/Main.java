package singleton.ejercicio11;

import java.lang.reflect.Modifier;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        // new LibraryConfig() no compila: el constructor es privado.
        System.out.println("Constructor privado: "
                + Modifier.isPrivate(LibraryConfig.class.getDeclaredConstructors()[0].getModifiers()));

        ModuloPrestamos prestamos = new ModuloPrestamos();
        ModuloConsultas consultas = new ModuloConsultas();

        System.out.println("\n--- Comprobacion de identidad ---");
        System.out.println("prestamos.getConfig() == consultas.getConfig() -> "
                + (prestamos.getConfig() == consultas.getConfig()));

        LocalDate hoy = LocalDate.of(2026, 11, 29);
        System.out.println("\n--- Configuracion inicial ---");
        System.out.println("Consultas: " + consultas.resumen());
        System.out.println("Prestamos: socio con 3 libros puede prestar? " + prestamos.puedePrestar(3));
        System.out.println("Prestamos: devolucion de un prestamo de hoy -> " + prestamos.fechaDevolucion(hoy));

        System.out.println("\n--- Se modifica desde el modulo de prestamos ---");
        prestamos.getConfig().setNombre("Biblioteca Municipal Sarmiento");
        prestamos.getConfig().setMaxLibrosPorSocio(5);
        prestamos.getConfig().setPlazoDevolucionDias(21);

        System.out.println("Consultas: " + consultas.resumen());
        System.out.println("Prestamos: socio con 3 libros puede prestar? " + prestamos.puedePrestar(3));
        System.out.println("Prestamos: devolucion de un prestamo de hoy -> " + prestamos.fechaDevolucion(hoy));

        System.out.println("\n--- Valores invalidos ---");
        intentar(() -> consultas.getConfig().setNombre("   "));
        intentar(() -> consultas.getConfig().setMaxLibrosPorSocio(0));
        intentar(() -> consultas.getConfig().setPlazoDevolucionDias(-3));
        System.out.println("Configuracion sin cambios: " + consultas.resumen());
    }

    private static void intentar(Runnable accion) {
        try {
            accion.run();
        } catch (IllegalArgumentException e) {
            System.out.println("Rechazado: " + e.getMessage());
        }
    }
}
