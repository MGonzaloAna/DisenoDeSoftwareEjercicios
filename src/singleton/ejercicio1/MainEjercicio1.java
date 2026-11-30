package singleton.ejercicio1;

public class MainEjercicio1 {
    public static void main(String[] args) {
    Configuracion config1 = Configuracion.getInstancia();
    Configuracion config2 = Configuracion.getInstancia();

    System.out.println("Puerto: " + config1.getParametro("puerto"));
    System.out.println("App Name: " + config2.getParametro("appName"));
    System.out.println("¿Es la misma instancia?: " + (config1 == config2));
}
}

