package Observer.Ejercicio08;

import java.util.ArrayList;
import java.util.List;

interface ObservadorTarea {
    void cambioEstado(String nombreTarea, String nuevoEstado);
}

class NotificadorCorreo implements ObservadorTarea {
    @Override
    public void cambioEstado(String nombreTarea, String nuevoEstado) {
        System.out.println("CORREO: la tarea '" + nombreTarea
                + "' cambió a " + nuevoEstado);
    }
}

class ModuloEstadisticas implements ObservadorTarea {
    @Override
    public void cambioEstado(String nombreTarea, String nuevoEstado) {
        System.out.println("ESTADÍSTICAS: se registró el estado " + nuevoEstado);
    }
}

class Tarea {
    private final String nombre;
    private String estado = "Pendiente";
    private final List<ObservadorTarea> observadores = new ArrayList<>();

    public Tarea(String nombre) {
        this.nombre = nombre;
    }

    public void suscribir(ObservadorTarea observador) {
        observadores.add(observador);
    }

    public void cambiarEstado(String nuevoEstado) {
        estado = nuevoEstado;
        System.out.println("Tarea '" + nombre + "': " + estado);
        for (ObservadorTarea observador : observadores) {
            observador.cambioEstado(nombre, estado);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Tarea tarea = new Tarea("Diseñar pantalla de inicio");
        tarea.suscribir(new NotificadorCorreo());
        tarea.suscribir(new ModuloEstadisticas());

        tarea.cambiarEstado("En progreso");
        tarea.cambiarEstado("Finalizada");
    }
}
