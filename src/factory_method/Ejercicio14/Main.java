package factory_method.Ejercicio14;

// 1. Interfaz de Producto
interface GeneradorComprobante {
    void emitir(double subtotal, double impuesto);
}

// 2. Productos Concretos
class FacturaPDF implements GeneradorComprobante {
    @Override
    public void emitir(double subtotal, double impuesto) {
        double total = subtotal + impuesto;
        System.out.println("  ↳ [FACTURA PDF] Generando documento PDF para cliente final. Subtotal: $" + subtotal + " | IVA: $" + impuesto + " | Total: $" + total);
    }
}

class TicketCaja implements GeneradorComprobante {
    @Override
    public void emitir(double subtotal, double impuesto) {
        double total = subtotal + impuesto;
        System.out.println("  ↳ [TICKET CAJA] Imprimiendo ticket térmico 80mm. Total abonado: $" + total);
    }
}

// 3. Creador Abstracto
abstract class ComprobanteFactory {
    public abstract GeneradorComprobante crearGenerador();

    public void procesarYEmitir(double subtotal) {
        if (subtotal <= 0) {
            throw new IllegalArgumentException("El subtotal debe ser positivo.");
        }
        double impuesto = subtotal * 0.21;
        double total = subtotal + impuesto;

        System.out.printf("  ↳ [Validación] Subtotal: $%.2f | IVA (21%%): $%.2f | Total: $%.2f -> OK\n", subtotal, impuesto, total);

        GeneradorComprobante generador = crearGenerador();
        generador.emitir(subtotal, impuesto);
    }
}

// 4. Creadores Concretos
class FacturaPDFFactory extends ComprobanteFactory {
    @Override
    public GeneradorComprobante crearGenerador() {
        return new FacturaPDF();
    }
}

class TicketCajaFactory extends ComprobanteFactory {
    @Override
    public GeneradorComprobante crearGenerador() {
        return new TicketCaja();
    }
}

// 5. Clase de Ejecución
public class Main {
    public static void main(String[] args) {
        System.out.println("[VENTAS] Generando comprobante en formato PDF...");
        ComprobanteFactory factoryPDF = new FacturaPDFFactory();
        factoryPDF.procesarYEmitir(1000.0);

        System.out.println("\n[VENTAS] Generando comprobante en formato Ticket...");
        ComprobanteFactory factoryTicket = new TicketCajaFactory();
        factoryTicket.procesarYEmitir(500.0);
    }
}