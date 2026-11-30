package Observer.Ejercicio06;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

interface ObservadorCotizacion {
    void actualizar(String simbolo, double precio, double variacion);
}

class PanelInversor implements ObservadorCotizacion {
    private final String nombre;

    public PanelInversor(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void actualizar(String simbolo, double precio, double variacion) {
        System.out.printf("%s: %s = $%.2f (variación: %.2f%%)%n",
                nombre, simbolo, precio, variacion);
    }
}

class Mercado {
    private final List<ObservadorCotizacion> observadores =
            new CopyOnWriteArrayList<>();
    private double precioAnterior;

    public Mercado(double precioInicial) {
        precioAnterior = precioInicial;
    }

    public void suscribir(ObservadorCotizacion observador) {
        observadores.add(observador);
    }

    public void actualizarPrecio(String simbolo, double nuevoPrecio) {
        if (precioAnterior == 0) {
            return;
        }

        double variacion = ((nuevoPrecio - precioAnterior) / precioAnterior) * 100;
        System.out.printf("Nueva cotización de %s: $%.2f%n", simbolo, nuevoPrecio);

        for (ObservadorCotizacion observador : observadores) {
            observador.actualizar(simbolo, nuevoPrecio, variacion);
        }
        precioAnterior = nuevoPrecio;
    }
}

public class Main {
    public static void main(String[] args) {
        Mercado mercado = new Mercado(100.0);
        mercado.suscribir(new PanelInversor("Gráfico de líneas"));
        mercado.suscribir(new PanelInversor("Tabla de resumen"));
        mercado.suscribir(new PanelInversor("Alerta de volatilidad"));

        mercado.actualizarPrecio("ACME", 105.0);
        mercado.actualizarPrecio("ACME", 102.90);
    }
}
