package factory_method.Ejercicio06;

// 1. Interfaz de Producto
interface PasarelaPago {
    String procesarPago(double monto);
}

// 2. Productos Concretos
class PagoTarjetaCredito implements PasarelaPago {
    @Override
    public String procesarPago(double monto) {
        double recargo = monto * 0.05;
        return "  ↳ [Tarjeta de Crédito] Cobro procesado exitosamente por $" + String.format("%.2f", monto) +
                " (Recargo: $" + String.format("%.2f", recargo) + ") -> Comprobante #TC-884920";
    }
}

class PagoMonederoDigital implements PasarelaPago {
    @Override
    public String procesarPago(double monto) {
        return "  ↳ [Monedero Digital] Cobro procesado exitosamente por $" + String.format("%.2f", monto) +
                " (Descuento: $0.00) -> Comprobante #MD-119203";
    }
}

// 3. Creador Abstracto
abstract class PagoFactory {
    public abstract PasarelaPago crearPasarela();

    public void realizarCobro(double monto) {
        if (monto < 10.0) {
            throw new IllegalArgumentException("El monto mínimo de procesamiento es $10.00");
        }
        PasarelaPago pasarela = crearPasarela();
        System.out.println(pasarela.procesarPago(monto));
    }
}

// 4. Creadores Concretos
class TarjetaCreditoFactory extends PagoFactory {
    @Override public PasarelaPago crearPasarela() { return new PagoTarjetaCredito(); }
}

class MonederoDigitalFactory extends PagoFactory {
    @Override public PasarelaPago crearPasarela() { return new PagoMonederoDigital(); }
}

// 5. Clase de Ejecución
public class Main {
    public static void main(String[] args) {
        double montoCompra = 1500.0;

        System.out.println("💳 [E-COMMERCE] Procesando cobro con Tarjeta de Crédito...");
        PagoFactory factoryTarjeta = new TarjetaCreditoFactory();
        factoryTarjeta.realizarCobro(montoCompra);

        System.out.println("[E-COMMERCE] Procesando cobro con Monedero Digital...");
        PagoFactory factoryMonedero = new MonederoDigitalFactory();
        factoryMonedero.realizarCobro(montoCompra);
    }
}
