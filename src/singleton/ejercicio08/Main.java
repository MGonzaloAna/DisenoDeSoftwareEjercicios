package singleton.ejercicio08;

import singleton.ejercicio08.prueba.PruebasCheckout;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Parte 1: aplicacion real (raiz de composicion) ===");
        // Unico lugar donde se obtiene el Singleton; desde aqui se inyecta a quien lo necesite.
        PaymentService pasarela = PaymentGateway.getInstance();

        CheckoutService checkout = new CheckoutService(pasarela);
        SubscriptionService suscripciones = new SubscriptionService(pasarela);

        System.out.println(checkout.procesarPedido("Ana", 120.50));
        System.out.println(suscripciones.renovar("Ana", 9.99));
        try {
            checkout.procesarPedido("Bruno", -10);
        } catch (IllegalArgumentException e) {
            System.out.println("Validacion del pedido: " + e.getMessage());
        }
        System.out.println("Transacciones en la unica pasarela: "
                + PaymentGateway.getInstance().totalTransacciones());

        System.out.println("\n=== Parte 2: pruebas aisladas con doble de prueba ===");
        PruebasCheckout.ejecutar();
    }
}
