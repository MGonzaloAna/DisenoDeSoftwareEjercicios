package Observer.Ejercicio14;

import java.util.ArrayList;
import java.util.List;

interface ObservadorOfertas {
    void alBajarPrecio(String producto, double precioViejo, double precioNuevo);
}

class Producto {
    private String nombre;
    private double precio;
    private List<ObservadorOfertas> suscriptores = new ArrayList<>();

    public Producto(String nombre, double precioInicial) {
        this.nombre = nombre;
        this.precio = precioInicial;
    }

    public void suscribir(ObservadorOfertas obs) { suscriptores.add(obs); }

    public void cambiarPrecio(double nuevoPrecio) {
        if (nuevoPrecio < this.precio) {
            System.out.println("\n📉 [CATÁLOGO] " + nombre + " bajó de $" + precio + " a $" + nuevoPrecio);
            notificar(nuevoPrecio);
        }
        this.precio = nuevoPrecio;
    }

    private void notificar(double nuevoPrecio) {
        for (ObservadorOfertas obs : suscriptores) {
            obs.alBajarPrecio(this.nombre, this.precio, nuevoPrecio);
        }
    }
}

class AlertaEmail implements ObservadorOfertas {
    @Override
    public void alBajarPrecio(String producto, double precioViejo, double precioNuevo) {
        System.out.println("  ↳ [Email] Enviando correo: " + producto + " está en oferta a $" + precioNuevo);
    }
}

class AlertaAppWeb implements ObservadorOfertas {
    @Override
    public void alBajarPrecio(String producto, double precioViejo, double precioNuevo) {
        System.out.println("  ↳ [Web PopUp] Notificación de bajada de precio para: " + producto);
    }
}

public class Main {
    public static void main(String[] args) {
        Producto gorra = new Producto("Gorra Volcom Snapback", 15000.0);
        gorra.suscribir(new AlertaEmail());
        gorra.suscribir(new AlertaAppWeb());

        gorra.cambiarPrecio(12000.0);
        gorra.cambiarPrecio(13500.0);
    }
}
