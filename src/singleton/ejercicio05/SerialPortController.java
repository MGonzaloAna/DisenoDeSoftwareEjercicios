package singleton.ejercicio05;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Controlador del unico puerto serial fisico (simulado).
 * - Constructor privado + bandera atomica: bloquea tambien la duplicacion por reflexion.
 * - No implementa Cloneable ni Serializable: no se puede clonar ni deserializar otra copia.
 * - Un candado de exclusion mutua garantiza que solo un modulo use el puerto a la vez.
 */
public final class SerialPortController {

    private static final AtomicBoolean CREADO = new AtomicBoolean(false);

    private static final class Holder {
        private static final SerialPortController INSTANCE = new SerialPortController();
    }

    private final ReentrantLock puerto = new ReentrantLock();
    private volatile EstadoDispositivo estado = EstadoDispositivo.DISPONIBLE;
    private volatile String ultimoComando = "(ninguno)";

    private SerialPortController() {
        if (!CREADO.compareAndSet(false, true)) {
            throw new IllegalStateException(
                    "Ya existe un controlador: el puerto fisico es unico");
        }
    }

    public static SerialPortController getInstance() {
        return Holder.INSTANCE;
    }

    /** Validacion previa. Es informativa: la garantia real es el candado de enviarComando. */
    public boolean estaDisponible() {
        return estado == EstadoDispositivo.DISPONIBLE;
    }

    public EstadoDispositivo leerEstado() {
        return estado;
    }

    public String getUltimoComando() {
        return ultimoComando;
    }

    /** Devuelve true si el comando se ejecuto; false si el dispositivo estaba ocupado. */
    public boolean enviarComando(String comando) {
        if (comando == null || comando.isBlank()) {
            throw new IllegalArgumentException("Comando vacio");
        }
        if (!puerto.tryLock()) {
            System.out.println("[Puerto] RECHAZADO '" + comando + "': dispositivo ocupado");
            return false;
        }
        try {
            estado = EstadoDispositivo.OCUPADO;
            System.out.println("[Puerto] Ejecutando '" + comando + "'...");
            Thread.sleep(300); // simula el tiempo de respuesta del robot
            ultimoComando = comando;
            System.out.println("[Puerto] Completado '" + comando + "'");
            return true;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        } finally {
            estado = EstadoDispositivo.DISPONIBLE;
            puerto.unlock();
        }
    }
}
