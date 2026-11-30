package factory_method.Ejercicio16;

// 1. Interfaz de Producto
interface ServicioEnvio {
    double calcularCosto(double pesoKg, double distanciaKm);
    int estimarDiasEntrega();
    String getNombre();
}

// 2. Productos Concretos
class CorreoPostal implements ServicioEnvio {
    @Override public String getNombre() { return "Correo Postal"; }
    @Override public double calcularCosto(double pesoKg, double distanciaKm) { return 1500.0 + (pesoKg * 200.0) + (distanciaKm * 5.0); }
    @Override public int estimarDiasEntrega() { return 5; }
}

class EnvioExpreso implements ServicioEnvio {
    @Override public String getNombre() { return "Envío Expreso"; }
    @Override public double calcularCosto(double pesoKg, double distanciaKm) { return 3500.0 + (pesoKg * 350.0) + (distanciaKm * 10.0); }
    @Override public int estimarDiasEntrega() { return 1; }
}

class RetiroSucursal implements ServicioEnvio {
    @Override public String getNombre() { return "Retiro en Sucursal"; }
    @Override public double calcularCosto(double pesoKg, double distanciaKm) { return 0.0; }
    @Override public int estimarDiasEntrega() { return 0; }
}

// 3. Creador Abstracto
abstract class EnvioFactory {
    public abstract ServicioEnvio crearServicio();

    public void cotizarEnvio(double peso, double distancia) {
        ServicioEnvio servicio = crearServicio();
        double costo = servicio.calcularCosto(peso, distancia);
        int dias = servicio.estimarDiasEntrega();
        System.out.printf("  ↳ [%s] Tarifa final: $%.2f | Tiempo estimado: %d días hábiles.\n",
                servicio.getNombre(), costo, dias);
    }
}

// 4. Creadores Concretos
class CorreoPostalFactory extends EnvioFactory {
    @Override public ServicioEnvio crearServicio() { return new CorreoPostal(); }
}

class EnvioExpresoFactory extends EnvioFactory {
    @Override public ServicioEnvio crearServicio() { return new EnvioExpreso(); }
}

class RetiroSucursalFactory extends EnvioFactory {
    @Override public ServicioEnvio crearServicio() { return new RetiroSucursal(); }
}

// 5. Clase de Ejecución
public class Main {
    public static void main(String[] args) {
        double pesoPaquete = 2.5;
        double distanciaDistrito = 300.0;

        System.out.println("[LOGISTICA] Cotizando con Correo Postal...");
        EnvioFactory postal = new CorreoPostalFactory();
        postal.cotizarEnvio(pesoPaquete, distanciaDistrito);

        System.out.println("\n[LOGISTICA] Cotizando con Envío Expreso...");
        EnvioFactory expreso = new EnvioExpresoFactory();
        expreso.cotizarEnvio(pesoPaquete, distanciaDistrito);

        System.out.println("\n[LOGISTICA] Cotizando con Retiro en Sucursal...");
        EnvioFactory sucursal = new RetiroSucursalFactory();
        sucursal.cotizarEnvio(pesoPaquete, distanciaDistrito);
    }
}
