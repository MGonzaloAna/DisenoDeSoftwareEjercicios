package singleton.ejercicio08.prueba;

import singleton.ejercicio08.PaymentResult;
import singleton.ejercicio08.PaymentService;

/** Doble de prueba: no cobra nada real y registra como fue usado. */
public class FakePaymentService implements PaymentService {
    private final boolean aprobar;
    private int llamadas;
    private double ultimoMonto;

    public FakePaymentService(boolean aprobar) {
        this.aprobar = aprobar;
    }

    @Override
    public PaymentResult cobrar(String cliente, double monto) {
        llamadas++;
        ultimoMonto = monto;
        return aprobar ? new PaymentResult(true, "FAKE-1", "Aprobado")
                       : new PaymentResult(false, null, "Fondos insuficientes");
    }

    public int getLlamadas() { return llamadas; }
    public double getUltimoMonto() { return ultimoMonto; }
}
