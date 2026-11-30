package singleton.ejercicio20;

import singleton.ejercicio20.AppointmentManager.Resultado;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    static final String DR = "Dr. Gomez";
    static final LocalDate DIA = LocalDate.of(2026, 12, 1);

    public static void main(String[] args) throws Exception {
        Puesto recepcion = new Puesto("Recepcion");
        Puesto autoservicio = new Puesto("Autoservicio");
        AppointmentManager admin = AppointmentManager.getInstance();

        System.out.println("Ambos puestos usan el mismo administrador: "
                + (recepcion.getAdministrador() == autoservicio.getAdministrador()));

        admin.cargarAgenda(DR, DIA, List.of(LocalTime.of(9, 0), LocalTime.of(9, 30), LocalTime.of(10, 0), LocalTime.of(10, 30)));
        admin.cargarAgenda("Dra. Ruiz", DIA, List.of(LocalTime.of(14, 0), LocalTime.of(14, 30)));

        System.out.println("\n--- Agenda cargada, vista desde ambos puestos ---");
        mostrar("Recepcion", recepcion.verAgenda(DR, DIA));
        System.out.println("Autoservicio ve lo mismo: " + recepcion.verAgenda(DR, DIA).equals(autoservicio.verAgenda(DR, DIA)));

        System.out.println("\n--- Reserva y conflicto ---");
        System.out.println("Recepcion reserva 09:00 para Paciente-A -> " + recepcion.solicitar("Paciente-A", DR, DIA, LocalTime.of(9, 0)));
        System.out.println("Autoservicio intenta 09:00 para Paciente-B -> " + autoservicio.solicitar("Paciente-B", DR, DIA, LocalTime.of(9, 0)));
        System.out.println("Autoservicio intenta 12:00 (no existe) -> " + autoservicio.solicitar("Paciente-B", DR, DIA, LocalTime.of(12, 0)));
        mostrar("Autoservicio", autoservicio.verAgenda(DR, DIA));

        System.out.println("\n--- Cancelaciones ---");
        List<Turno> antes = admin.consultar(DR, DIA);
        System.out.println("Cancelar turno inexistente (11:00) -> " + admin.cancelar(DR, DIA, LocalTime.of(11, 0)));
        System.out.println("Cancelar turno ya libre (10:00) -> " + admin.cancelar(DR, DIA, LocalTime.of(10, 0)));
        System.out.println("Agenda sin cambios: " + antes.equals(admin.consultar(DR, DIA)));
        System.out.println("Cancelar turno ocupado (09:00) -> " + admin.cancelar(DR, DIA, LocalTime.of(9, 0)));
        mostrar("Recepcion", recepcion.verAgenda(DR, DIA));

        System.out.println("\n--- 20 hilos intentan reservar el MISMO turno (09:30) ---");
        final int HILOS = 20;
        AtomicInteger exitosas = new AtomicInteger();
        AtomicInteger rechazadas = new AtomicInteger();
        CountDownLatch salida = new CountDownLatch(1);
        Thread[] hilos = new Thread[HILOS];
        for (int i = 0; i < HILOS; i++) {
            final String paciente = String.format("Paciente-%02d", i + 1);
            final Puesto puesto = (i % 2 == 0) ? recepcion : autoservicio;   // alternan origen
            hilos[i] = new Thread(() -> {
                esperar(salida);
                Resultado r = puesto.solicitar(paciente, DR, DIA, LocalTime.of(9, 30));
                if (r == Resultado.CONFIRMADO) exitosas.incrementAndGet(); else rechazadas.incrementAndGet();
            });
            hilos[i].start();
        }
        salida.countDown();
        for (Thread t : hilos) t.join();

        System.out.println("Solicitudes exitosas: " + exitosas.get() + " | rechazadas: " + rechazadas.get());
        mostrar("Agenda final", admin.consultar(DR, DIA));
    }

    private static void mostrar(String titulo, List<Turno> turnos) {
        System.out.println(titulo + " - " + DR + " " + DIA + ":");
        turnos.forEach(t -> System.out.println("   " + t.hora() + " -> " + t.estado()));
    }

    private static void esperar(CountDownLatch latch) {
        try {
            latch.await();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
