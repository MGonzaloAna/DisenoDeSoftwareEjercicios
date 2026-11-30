package Observer.Ejercicio18;

import java.util.ArrayList;
import java.util.List;

interface OyenteInventario {
    void enCambioStock(String producto, int nuevoStock);
}

class Inventario {
    private String producto;
    private int stock;
    private List<OyenteInventario> oyentes = new ArrayList<>();

    public Inventario(String producto, int stock) {
        this.producto = producto;
        this.stock = stock;
    }

    public void registrarOyente(OyenteInventario o) { oyentes.add(o); }

    public void modificarStock(int cantidad) {
        this.stock += cantidad;
        System.out.println("\n📦 [INVENTARIO] Stock ajustado de " + producto + ": " + this.stock);
        for (OyenteInventario o : oyentes) {
            o.enCambioStock(producto, this.stock);
        }
    }
}

class ModuloFacturacion implements OyenteInventario {
    @Override
    public void enCambioStock(String producto, int nuevoStock) {
        System.out.println("  ↳ [Facturación] Actualizando presupuesto comercial...");
    }
}

class ModuloEstadisticas implements OyenteInventario {
    @Override
    public void enCambioStock(String producto, int nuevoStock) {
        System.out.println("  ↳ [Estadísticas] Recalculando métricas de rotación...");
    }
}

public class Main {
    public static void main(String[] args) {
        Inventario inv = new Inventario("Gorra Hurley", 10);
        inv.registrarOyente(new ModuloFacturacion());
        inv.registrarOyente(new ModuloEstadisticas());

        inv.modificarStock(-2);
    }
}
