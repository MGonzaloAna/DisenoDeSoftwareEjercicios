package singleton.ejercicio08.prueba;

import singleton.ejercicio08.CheckoutService;

/** Pruebas unitarias manuales (sin librerias) usando el doble de prueba. */
public class PruebasCheckout {

    public static void ejecutar() {
        // 1) Pago aprobado
        FakePaymentService fakeOk = new FakePaymentService(true);
        String r1 = new CheckoutService(fakeOk).procesarPedido("Ana", 100.0);
        verificar("Pago aprobado confirma el pedido", r1.contains("confirmado"));
        verificar("Se cobro una sola vez el monto correcto", fakeOk.getLlamadas() == 1 && fakeOk.getUltimoMonto() == 100.0);

        // 2) Pago rechazado
        FakePaymentService fakeNo = new FakePaymentService(false);
        String r2 = new CheckoutService(fakeNo).procesarPedido("Bruno", 50.0);
        verificar("Pago rechazado rechaza el pedido", r2.contains("rechazado"));

        // 3) Validacion: no debe llegar a la pasarela
        FakePaymentService fakeNoUsado = new FakePaymentService(true);
        boolean lanzo = false;
        try {
            new CheckoutService(fakeNoUsado).procesarPedido("Carla", -5);
        } catch (IllegalArgumentException e) {
            lanzo = true;
        }
        verificar("Total negativo lanza excepcion sin cobrar", lanzo && fakeNoUsado.getLlamadas() == 0);
    }

    private static void verificar(String nombre, boolean condicion) {
        System.out.println((condicion ? "[PASS] " : "[FAIL] ") + nombre);
    }
}
