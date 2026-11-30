package factory_method.Ejercicio19;

// 1. Interfaz de Producto
interface SensorIoT {
    void conectar() throws Exception;
    String leerDatos();
}

// 2. Productos Concretos
class SensorModbus implements SensorIoT {
    private String direccionMemoria;

    public SensorModbus(String direccionMemoria) {
        this.direccionMemoria = direccionMemoria;
    }

    @Override
    public void conectar() throws Exception {
        if (direccionMemoria == null || direccionMemoria.isEmpty()) {
            throw new IllegalArgumentException("Dirección ModBus inválida.");
        }
        System.out.println("  ↳ [ModBus Sensor] Inicializando bus en dirección " + direccionMemoria + " con baudrate 9600...");
    }

    @Override
    public String leerDatos() {
        return "Temperatura = 24.5°C";
    }
}

class SensorI2C implements SensorIoT {
    private int direccionHex;

    public SensorI2C(int direccionHex) {
        this.direccionHex = direccionHex;
    }

    @Override
    public void conectar() throws Exception {
        if (direccionHex <= 0) {
            throw new IllegalArgumentException("Dirección I2C errónea.");
        }
        System.out.println("  ↳ [I2C Sensor] Conectando dispositivo SDA/SCL en canal " + direccionHex + "...");
    }

    @Override
    public String leerDatos() {
        return "Humedad = 60%";
    }
}

// 3. Creador Abstracto
abstract class SensorFactory {
    public abstract SensorIoT crearSensor();

    public void ejecutarMonitoreo() {
        try {
            SensorIoT sensor = crearSensor();
            sensor.conectar();
            System.out.println("  ↳ [" + sensor.getClass().getSimpleName() + "] Lectura telemétrica: " + sensor.leerDatos());
        } catch (Exception e) {
            System.out.println("  ↳ [ERROR HARDWARE] Fallo de inicialización: " + e.getMessage());
        }
    }
}

// 4. Creadores Concretos
class ModbusSensorFactory extends SensorFactory {
    private String dir;
    public ModbusSensorFactory(String dir) { this.dir = dir; }

    @Override
    public SensorIoT crearSensor() {
        return new SensorModbus(dir);
    }
}

class I2CSensorFactory extends SensorFactory {
    private int canal;
    public I2CSensorFactory(int canal) { this.canal = canal; }

    @Override
    public SensorIoT crearSensor() {
        return new SensorI2C(canal);
    }
}

// 5. Clase de Ejecución
public class Main {
    public static void main(String[] args) {
        System.out.println("[IOT PLATFORM] Conectando sensor mediante protocolo ModBus...");
        SensorFactory factoryModbus = new ModbusSensorFactory("0x03");
        factoryModbus.ejecutarMonitoreo();

        System.out.println("\n[IOT PLATFORM] Conectando sensor mediante protocolo I2C...");
        SensorFactory factoryI2C = new I2CSensorFactory(1);
        factoryI2C.ejecutarMonitoreo();
    }
}
