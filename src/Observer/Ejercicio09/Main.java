package Observer.Ejercicio09;

import java.util.*;
import java.util.concurrent.*;

class Evento {
    private final String tipo;
    private final String datos;

    public Evento(String tipo, String datos) {
        this.tipo = tipo;
        this.datos = datos;
    }

    public String getTipo() {
        return tipo;
    }

    public String getDatos() {
        return datos;
    }
}

interface ObservadorEvento {
    void procesar(Evento evento);
}

class BusEventos {
    private final Map<String, List<ObservadorEvento>> suscriptores =
            new ConcurrentHashMap<>();
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    public void suscribir(String tipo, ObservadorEvento observador) {
        suscriptores.computeIfAbsent(tipo, clave -> new CopyOnWriteArrayList<>())
                .add(observador);
    }

    public void publicar(Evento evento) {
        List<ObservadorEvento> lista = suscriptores.get(evento.getTipo());
        if (lista == null) {
            System.out.println("No hay suscriptores para " + evento.getTipo());
            return;
        }

        for (ObservadorEvento observador : lista) {
            executor.submit(() -> {
                try {
                    observador.procesar(evento);
                } catch (Exception e) {
                    System.out.println("Error en un observador: " + e.getMessage());
                }
            });
        }
    }

    public void cerrar() {
        executor.shutdown();
        try {
            if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}

public class Main {
    public static void main(String[] args) {
        BusEventos bus = new BusEventos();

        bus.suscribir("UsuarioRegistrado", evento ->
                System.out.println("Servicio de bienvenida: " + evento.getDatos()));
        bus.suscribir("PagoAprobado", evento ->
                System.out.println("Servicio de facturación: " + evento.getDatos()));
        bus.suscribir("PagoAprobado", evento -> {
            throw new RuntimeException("servicio de puntos no disponible");
        });

        bus.publicar(new Evento("UsuarioRegistrado", "Usuario #25"));
        bus.publicar(new Evento("PagoAprobado", "Pago #9001"));
        bus.cerrar();
        System.out.println("Procesamiento de eventos finalizado.");
    }
}
