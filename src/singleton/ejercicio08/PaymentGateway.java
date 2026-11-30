package singleton.ejercicio08;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Pasarela de pago: sigue siendo Singleton (una unica instancia en el proceso),
 * pero ahora implementa PaymentService para poder ser inyectada.
 */
public final class PaymentGateway implements PaymentService {

    private static final class Holder {
        private static final PaymentGateway INSTANCE = new PaymentGateway();
    }

    private final AtomicInteger transacciones = new AtomicInteger();

    private PaymentGateway() {
        System.out.println("[PaymentGateway] Instancia unica creada");
    }

    public static PaymentGateway getInstance() {
        return Holder.INSTANCE;
    }

    @Override
    public PaymentResult cobrar(String cliente, double monto) {
        if (monto <= 0) {
            return new PaymentResult(false, null, "Monto invalido");
        }
        String id = String.format("TX-%04d", transacciones.incrementAndGet());
        System.out.printf("[PaymentGateway] Cobrando $%.2f a %s -> %s%n", monto, cliente, id);
        return new PaymentResult(true, id, "Aprobado");
    }

    public int totalTransacciones() {
        return transacciones.get();
    }
}
