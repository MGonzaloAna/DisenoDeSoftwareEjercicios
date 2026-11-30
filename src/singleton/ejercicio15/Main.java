package singleton.ejercicio15;

import singleton.ejercicio15.ReadingRoomReservations.Resultado;

import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    public static void main(String[] args) throws Exception {
        final int SOLICITUDES = 40;
        Set<Object> instanciasVistas = ConcurrentHashMap.newKeySet();
        AtomicInteger confirmadas = new AtomicInteger();
        AtomicInteger sinLugar = new AtomicInteger();
        AtomicInteger duplicadas = new AtomicInteger();
        CountDownLatch inicio = new CountDownLatch(1);

        // Supervisor: mientras corre la simulacion verifica los invariantes.
        AtomicBoolean corriendo = new AtomicBoolean(true);
        AtomicInteger maxActivas = new AtomicInteger();
        AtomicInteger minDisponibles = new AtomicInteger(Integer.MAX_VALUE);
        Thread supervisor = new Thread(() -> {
            ReadingRoomReservations sala = ReadingRoomReservations.getInstance();
            while (corriendo.get()) {
                maxActivas.accumulateAndGet(sala.reservasActivas().size(), Math::max);
                minDisponibles.accumulateAndGet(sala.lugaresDisponibles(), Math::min);
            }
        }, "Supervisor");

        Thread[] puestos = new Thread[SOLICITUDES];
        for (int i = 0; i < SOLICITUDES; i++) {
            final String socio = String.format("SOC-%03d", i + 1);
            puestos[i] = new Thread(() -> {
                esperar(inicio);                                   // todos arrancan a la vez
                ReadingRoomReservations sala = ReadingRoomReservations.getInstance();
                instanciasVistas.add(sala);
                Resultado r = sala.reservar(socio);
                switch (r) {
                    case CONFIRMADA -> confirmadas.incrementAndGet();
                    case SIN_LUGAR -> sinLugar.incrementAndGet();
                    case DUPLICADA -> duplicadas.incrementAndGet();
                }
            }, "Puesto-" + (i + 1));
            puestos[i].start();
        }
        supervisor.start();
        inicio.countDown();
        for (Thread t : puestos) t.join();
        corriendo.set(false);
        supervisor.join();

        ReadingRoomReservations sala = ReadingRoomReservations.getInstance();
        System.out.println("--- Simulacion: " + SOLICITUDES + " solicitudes concurrentes de socios distintos para "
                + ReadingRoomReservations.CAPACIDAD + " lugares ---");
        System.out.println("Instancias distintas vistas por los hilos: " + instanciasVistas.size());
        System.out.println("Confirmadas: " + confirmadas.get() + " | Sin lugar: " + sinLugar.get()
                + " | Duplicadas: " + duplicadas.get());
        System.out.println("Maximo de reservas activas observado: " + maxActivas.get()
                + " (limite " + ReadingRoomReservations.CAPACIDAD + ")");
        System.out.println("Minimo de lugares disponibles observado: " + minDisponibles.get() + " (nunca negativo)");
        System.out.println("Reservas activas ahora: " + sala.reservasActivas().size()
                + " | Lugares disponibles: " + sala.lugaresDisponibles());

        List<String> activas = sala.reservasActivas();
        String primero = activas.get(0);
        String segundo = activas.get(1);

        System.out.println("\n--- Cancelaciones ---");
        System.out.println("Cancelar una reserva existente -> " + sala.cancelar(primero)
                + " | disponibles: " + sala.lugaresDisponibles());
        System.out.println("Cancelar reserva inexistente (SOC-999) -> " + sala.cancelar("SOC-999")
                + " | disponibles: " + sala.lugaresDisponibles());

        System.out.println("\n--- Duplicados y cupo ---");
        System.out.println("Reservar de nuevo un socio que ya tiene lugar -> " + sala.reservar(segundo));
        System.out.println("Reservar SOC-500 (hay 1 lugar libre) -> " + sala.reservar("SOC-500"));
        System.out.println("Reservar SOC-501 (sala llena) -> " + sala.reservar("SOC-501"));
        System.out.println("Lugares disponibles: " + sala.lugaresDisponibles());
    }

    private static void esperar(CountDownLatch latch) {
        try {
            latch.await();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
