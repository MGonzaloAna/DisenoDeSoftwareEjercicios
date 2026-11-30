package singleton.ejercicio16;

import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        System.out.println("Instancias creadas antes de la primera solicitud: " + HospitalConfig.getInstanciasCreadas());

        System.out.println("\n--- Se crea Recepcion (primera solicitud de la configuracion) ---");
        Recepcion recepcion = new Recepcion();
        System.out.println("Instancias creadas: " + HospitalConfig.getInstanciasCreadas());

        System.out.println("\n--- Se crea Consultorio y se piden mas referencias ---");
        Consultorio consultorio = new Consultorio();
        HospitalConfig otra = HospitalConfig.getInstance();
        HospitalConfig otraMas = HospitalConfig.getInstance();
        System.out.println("Instancias creadas: " + HospitalConfig.getInstanciasCreadas()
                + " (las consultas posteriores no construyen nada)");
        System.out.println("recepcion == consultorio == otra == otraMas -> "
                + (recepcion.getConfig() == consultorio.getConfig() && otra == otraMas && otra == recepcion.getConfig()));

        System.out.println("\n--- Configuracion inicial ---");
        System.out.println("Recepcion:   " + recepcion.cartel());
        System.out.println("Consultorio: " + consultorio.agenda());

        System.out.println("\n--- Cambios hechos desde el consultorio se ven en recepcion ---");
        consultorio.getConfig().setNombre("Hospital Regional del Valle");
        consultorio.getConfig().setHorario(LocalTime.of(7, 30), LocalTime.of(19, 30));
        consultorio.getConfig().setDuracionTurnoMin(30);
        System.out.println("Recepcion:   " + recepcion.cartel());
        System.out.println("Consultorio: " + consultorio.agenda());

        System.out.println("\n--- Valores invalidos ---");
        intentar(() -> recepcion.getConfig().setDuracionTurnoMin(0));
        intentar(() -> recepcion.getConfig().setHorario(LocalTime.of(18, 0), LocalTime.of(8, 0)));
        intentar(() -> recepcion.getConfig().setHorario(LocalTime.of(9, 0), LocalTime.of(9, 0)));
        intentar(() -> recepcion.getConfig().setNombre(""));
        System.out.println("Sin cambios: " + consultorio.agenda());
    }

    private static void intentar(Runnable accion) {
        try {
            accion.run();
        } catch (IllegalArgumentException e) {
            System.out.println("Rechazado: " + e.getMessage());
        }
    }
}
