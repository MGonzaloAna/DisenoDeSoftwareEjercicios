package factory_method.Ejercicio13;

// 1. Interfaz de Producto
interface CanalAlerta {
    void enviar(String mensaje);
}

// 2. Productos Concretos
class AlertaConsola implements CanalAlerta {
    @Override
    public void enviar(String mensaje) {
        System.out.println("  ↳ [ALERTA CONSOLA] " + mensaje);
    }
}

class AlertaArchivo implements CanalAlerta {
    @Override
    public void enviar(String mensaje) {
        System.out.println("  ↳ [ALERTA ARCHIVO] Writing to system_alerts.log: " + mensaje);
    }
}

// 3. Creador Abstracto
abstract class AlertaFactory {
    public abstract CanalAlerta crearCanal();

    public void emitirAlerta(String mensaje) {
        CanalAlerta canal = crearCanal();
        canal.enviar(mensaje);
    }
}

// 4. Creadores Concretos
class AlertaConsolaFactory extends AlertaFactory {
    @Override
    public CanalAlerta crearCanal() {
        return new AlertaConsola();
    }
}

class AlertaArchivoFactory extends AlertaFactory {
    @Override
    public CanalAlerta crearCanal() {
        return new AlertaArchivo();
    }
}

// 5. Clase de Ejecución
public class Main {
    public static void main(String[] args) {
        String mensajeServidor = "⚠️ Memoria RAM alcanzando el 88% de uso.";

        System.out.println("🖥️ [MONITOR] Enviando alerta por Consola...");
        AlertaFactory factoryConsola = new AlertaConsolaFactory();
        factoryConsola.emitirAlerta(mensajeServidor);

        System.out.println("[MONITOR] Enviando alerta por Archivo Log...");
        AlertaFactory factoryArchivo = new AlertaArchivoFactory();
        factoryArchivo.emitirAlerta(mensajeServidor);
    }
}
