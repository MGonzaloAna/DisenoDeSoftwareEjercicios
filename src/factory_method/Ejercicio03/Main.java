package factory_method.Ejercicio03;

// 1. Interfaz de Producto
interface Notificador {
    void enviarMensaje(String mensaje);
}

// 2. Productos Concretos
class NotificadorEmail implements Notificador {
    @Override
    public void enviarMensaje(String mensaje) {
        System.out.println("  ↳ [EMAIL] Enviando correo a usuario: " + mensaje);
    }
}

class NotificadorSMS implements Notificador {
    @Override
    public void enviarMensaje(String mensaje) {
        System.out.println("  ↳ [SMS] Enviando SMS al número registrado: " + mensaje);
    }
}

// 3. Creador Abstracto
abstract class NotificacionFactory {
    public abstract Notificador crearNotificador();

    public void notificar(String mensaje) {
        Notificador notificador = crearNotificador();
        notificador.enviarMensaje(mensaje);
    }
}

// 4. Creadores Concretos
class EmailNotificacionFactory extends NotificacionFactory {
    @Override
    public Notificador crearNotificador() {
        return new NotificadorEmail();
    }
}

class SMSNotificacionFactory extends NotificacionFactory {
    @Override
    public Notificador crearNotificador() {
        return new NotificadorSMS();
    }
}

// 5. Clase de Ejecución
public class Main {
    public static void main(String[] args) {
        String codigo = "Tu código de verificación es 49821.";

        System.out.println("📧 [NOTIFICACIÓN] Enviando correo electrónico...");
        NotificacionFactory factoryEmail = new EmailNotificacionFactory();
        factoryEmail.notificar(codigo);

        System.out.println("[NOTIFICACIÓN] Enviando mensaje SMS...");
        NotificacionFactory factorySMS = new SMSNotificacionFactory();
        factorySMS.notificar(codigo);
    }
}
