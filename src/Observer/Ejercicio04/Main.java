package Observer.Ejercicio04;

import java.util.ArrayList;
import java.util.List;

interface ObservadorStock {
    void stockBajo(String producto, int cantidad);
}

class DepartamentoCompras implements ObservadorStock {
    @Override
    public void stockBajo(String producto, int cantidad) {
        System.out.println("COMPRAS: solicitar reposición de " + producto
                + ". Stock actual: " + cantidad);
    }
}

class DepartamentoMarketing implements ObservadorStock {
    @Override
    public void stockBajo(String producto, int cantidad) {
        System.out.println("MARKETING: preparar campaña para " + producto);
    }
}

class Producto {
    private final String nombre;
    private final int umbralMinimo;
    private int stock;
    private final List<ObservadorStock> observadores = new ArrayList<>();
    private boolean alertaEnviada = false;

    public Producto(String nombre, int stock, int umbralMinimo) {
        this.nombre = nombre;
        this.stock = stock;
        this.umbralMinimo = umbralMinimo;
    }

    public void suscribir(ObservadorStock observador) {
        observadores.add(observador);
    }

    public void vender(int cantidad) {
        if (cantidad <= 0 || cantidad > stock) {
            System.out.println("Venta no válida.");
            return;
        }

        stock -= cantidad;
        System.out.println("Venta realizada. Stock de " + nombre + ": " + stock);

        if (stock < umbralMinimo && !alertaEnviada) {
            alertaEnviada = true;
            notificar();
        }
    }

    private void notificar() {
        for (ObservadorStock observador : observadores) {
            observador.stockBajo(nombre, stock);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Producto producto = new Producto("Auriculares", 12, 5);
        producto.suscribir(new DepartamentoCompras());
        producto.suscribir(new DepartamentoMarketing());

        producto.vender(4);
        producto.vender(5);
    }
}
