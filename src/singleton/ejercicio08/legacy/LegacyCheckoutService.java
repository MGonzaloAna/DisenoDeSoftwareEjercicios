package singleton.ejercicio08.legacy;

import singleton.ejercicio08.PaymentGateway;
import singleton.ejercicio08.PaymentResult;

/**
 * ANTES (diseno rigido): la clase llama al Singleton de forma estatica dentro de su logica.
 * No se puede reemplazar la pasarela por un doble de prueba, por lo que no es testeable
 * de forma aislada. Se conserva solo como referencia del "antes".
 */
public class LegacyCheckoutService {
    public String procesarPedido(String cliente, double total) {
        PaymentResult r = PaymentGateway.getInstance().cobrar(cliente, total); // acoplamiento global
        return r.aprobado() ? "Pedido confirmado (" + r.idTransaccion() + ")" : "Pedido rechazado";
    }
}
