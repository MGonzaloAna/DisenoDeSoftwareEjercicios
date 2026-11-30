package singleton.ejercicio08;

/** Segundo consumidor: comparte la misma pasarela sin conocerla directamente. */
public class SubscriptionService {
    private final PaymentService pagos;

    public SubscriptionService(PaymentService pagos) {
        this.pagos = pagos;
    }

    public String renovar(String cliente, double monto) {
        PaymentResult r = pagos.cobrar(cliente, monto);
        return r.aprobado() ? "Suscripcion renovada (" + r.idTransaccion() + ")"
                            : "Renovacion fallida: " + r.mensaje();
    }
}
