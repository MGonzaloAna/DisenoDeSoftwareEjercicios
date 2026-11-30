package factory_method.Ejercicio09;

// 1. Interfaz de Producto
interface ConectorIoT {
    void conectar() throws Exception;
    String getEstadoOperativo();
}

// 2. Productos Concretos
class ConectorMQTT implements ConectorIoT {
    private String brokerUrl;

    public ConectorMQTT(String brokerUrl) {
        this.brokerUrl = brokerUrl;
    }

    @Override
    public void conectar() throws Exception {
        if (brokerUrl == null || brokerUrl.isEmpty()) {
            throw new IllegalArgumentException("URL del broker MQTT no configurada.");
        }
        System.out.println("  ↳ [Conector MQTT] Conectando a broker " + brokerUrl + " [QoS 1] -> Conexión Exitosa.");
    }

    @Override public String getEstadoOperativo() { return "ACTIVO"; }
}

class ConectorCoAP implements ConectorIoT {
    private String endpointUrl;

    public ConectorCoAP(String endpointUrl) {
        this.endpointUrl = endpointUrl;
    }

    @Override
    public void conectar() throws Exception {
        if (endpointUrl == null || endpointUrl.isEmpty()) {
            throw new IllegalArgumentException("Endpoint CoAP no configurado.");
        }
        System.out.println("  ↳ [Conector CoAP] Conectando a recurso " + endpointUrl + " [UDP Confirmed] -> Conexión Exitosa.");
    }

    @Override public String getEstadoOperativo() { return "ACTIVO"; }
}

// 3. Creador Abstracto
abstract class ConectorIoTFactory {
    public abstract ConectorIoT crearConector();

    public void iniciarCanal() {
        try {
            ConectorIoT conector = crearConector();
            conector.conectar();
            System.out.println("  ↳ [Métrica " + conector.getClass().getSimpleName().replace("Conector", "") + "] Estado operativo: " + conector.getEstadoOperativo());
        } catch (Exception e) {
            System.out.println("  ↳ ❌ [ERROR CONEXIÓN] No se pudo inicializar el canal IoT: " + e.getMessage());
        }
    }
}

// 4. Creadores Concretos
class MQTTConectorFactory extends ConectorIoTFactory {
    private String url;
    public MQTTConectorFactory(String url) { this.url = url; }

    @Override public ConectorIoT crearConector() { return new ConectorMQTT(url); }
}

class CoAPConectorFactory extends ConectorIoTFactory {
    private String url;
    public CoAPConectorFactory(String url) { this.url = url; }

    @Override public ConectorIoT crearConector() { return new ConectorCoAP(url); }
}

// 5. Clase de Ejecución
public class Main {
    public static void main(String[] args) {
        System.out.println("🌐 [TELEMETRÍA IoT] Estableciendo canal mediante protocolo MQTT...");
        ConectorIoTFactory factoryMQTT = new MQTTConectorFactory("mqtt://iot.broker.com:1883");
        factoryMQTT.iniciarCanal();

        System.out.println("[TELEMETRÍA IoT] Estableciendo canal mediante protocolo CoAP...");
        ConectorIoTFactory factoryCoAP = new CoAPConectorFactory("coap://sensor.local:5683");
        factoryCoAP.iniciarCanal();
    }
}
