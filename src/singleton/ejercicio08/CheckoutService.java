package singleton.ejercicio08;

/** Consumidor: recibe el servicio por constructor, no sabe que existe un Singleton. */
public class CheckoutService {
    private final PaymentService pagos;

    public CheckoutService(PaymentService pagos) {
        this.pagos = pagos;
    }

    public String procesarPedido(String cliente, double total) {
        if (total <= 0) throw new IllegalArgumentException("El total debe ser positivo");
        PaymentResult r = pagos.cobrar(cliente, total);
        return r.aprobado()
                ? "Pedido confirmado (" + r.idTransaccion() + ")"
                : "Pedido rechazado: " + r.mensaje();
    }
}
