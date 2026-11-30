package Observer.Ejercicio01;

import java.util.ArrayList;
import java.util.List;

interface ObservadorTemperatura {
    void actualizar(double temperatura);
}

class Pantalla implements ObservadorTemperatura {
    private final String nombre;

    public Pantalla(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void actualizar(double temperatura) {
        System.out.println(nombre + " muestra: " + temperatura + " °C");
    }
}

class EstacionMeteorologica {
    private final List<ObservadorTemperatura> observadores = new ArrayList<>();
    private double temperatura;

    public void suscribir(ObservadorTemperatura observador) {
        observadores.add(observador);
    }

    public void desuscribir(ObservadorTemperatura observador) {
        observadores.remove(observador);
    }

    public void cambiarTemperatura(double nuevaTemperatura) {
        temperatura = nuevaTemperatura;
        System.out.println("La temperatura cambió a " + temperatura + " °C");
        notificar();
    }

    private void notificar() {
        for (ObservadorTemperatura observador : observadores) {
            observador.actualizar(temperatura);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        EstacionMeteorologica estacion = new EstacionMeteorologica();
        Pantalla pantalla1 = new Pantalla("Pantalla recepción");
        Pantalla pantalla2 = new Pantalla("Pantalla segundo piso");

        estacion.suscribir(pantalla1);
        estacion.suscribir(pantalla2);
        estacion.cambiarTemperatura(24.5);

        System.out.println("Se desuscribe la pantalla del segundo piso.");
        estacion.desuscribir(pantalla2);
        estacion.cambiarTemperatura(26.0);
    }
}
