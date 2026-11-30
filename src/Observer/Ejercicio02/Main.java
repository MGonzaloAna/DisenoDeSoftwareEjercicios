package Observer.Ejercicio02;

import java.util.ArrayList;
import java.util.List;

interface ObservadorReproductor {
    void actualizar(String cancion, String estado);
}

class VistaReproductor implements ObservadorReproductor {
    private final String nombre;

    public VistaReproductor(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void actualizar(String cancion, String estado) {
        System.out.println(nombre + " -> " + cancion + " | " + estado);
    }
}

class Reproductor {
    private final List<ObservadorReproductor> observadores = new ArrayList<>();
    private String cancion = "Sin canción";
    private String estado = "Detenido";

    public void suscribir(ObservadorReproductor observador) {
        observadores.add(observador);
    }

    public void cambiarCancion(String nuevaCancion) {
        cancion = nuevaCancion;
        notificar();
    }

    public void cambiarEstado(String nuevoEstado) {
        estado = nuevoEstado;
        notificar();
    }

    private void notificar() {
        for (ObservadorReproductor observador : observadores) {
            observador.actualizar(cancion, estado);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Reproductor reproductor = new Reproductor();

        reproductor.suscribir(new VistaReproductor("Barra inferior"));
        reproductor.suscribir(new VistaReproductor("Ventana flotante"));
        reproductor.suscribir(new VistaReproductor("Widget principal"));

        reproductor.cambiarCancion("Persiana americana");
        reproductor.cambiarEstado("Reproduciendo");
        reproductor.cambiarEstado("Pausado");
    }
}
