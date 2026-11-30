package singleton.ejercicio05;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("--- Misma referencia en todos los modulos ---");
        SerialPortController moduloBrazo = SerialPortController.getInstance();
        SerialPortController moduloPinza = SerialPortController.getInstance();
        System.out.println("moduloBrazo == moduloPinza -> " + (moduloBrazo == moduloPinza));
        System.out.println("Mismo hash de identidad    -> "
                + (System.identityHashCode(moduloBrazo) == System.identityHashCode(moduloPinza)));

        System.out.println("\n--- Intento de duplicar la instancia por reflexion ---");
        try {
            Constructor<SerialPortController> c = SerialPortController.class.getDeclaredConstructor();
            c.setAccessible(true);
            c.newInstance();
        } catch (InvocationTargetException e) {
            System.out.println("BLOQUEADO: " + e.getCause().getMessage());
        }

        System.out.println("\n--- Dos modulos intentan usar el puerto a la vez ---");
        System.out.println("Estado inicial: " + moduloBrazo.leerEstado());

        Thread hiloBrazo = new Thread(() -> moduloBrazo.enviarComando("MOVER_BRAZO 90"), "Modulo-Brazo");
        hiloBrazo.start();

        while (moduloPinza.estaDisponible()) Thread.sleep(10); // espera a que el brazo tome el puerto
        System.out.println("Pinza consulta -> disponible? " + moduloPinza.estaDisponible()
                + " (estado: " + moduloPinza.leerEstado() + ")");
        moduloPinza.enviarComando("CERRAR_PINZA");   // sera rechazado

        hiloBrazo.join();

        System.out.println("\n--- Con el puerto liberado ---");
        System.out.println("Pinza consulta -> disponible? " + moduloPinza.estaDisponible());
        moduloPinza.enviarComando("CERRAR_PINZA");
        System.out.println("Estado final: " + moduloBrazo.leerEstado()
                + " | ultimo comando: " + moduloBrazo.getUltimoComando());
    }
}
