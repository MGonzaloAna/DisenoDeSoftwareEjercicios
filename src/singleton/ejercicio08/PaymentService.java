package singleton.ejercicio08;

/** Abstraccion de la que dependen los consumidores (inversion de dependencias). */
public interface PaymentService {
    PaymentResult cobrar(String cliente, double monto);
}
