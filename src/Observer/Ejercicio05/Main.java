package Observer.Ejercicio05;

import java.util.ArrayList;
import java.util.List;

interface ObservadorEmergencia {
    void detectarHumo(String ubicacion);
}

class CentralAlarmas implements ObservadorEmergencia {
    @Override
    public void detectarHumo(String ubicacion) {
        System.out.println("CENTRAL: alarma activada en " + ubicacion);
    }
}

class SistemaRociadores implements ObservadorEmergencia {
    @Override
    public void detectarHumo(String ubicacion) {
        System.out.println("ROCIADORES: activados en " + ubicacion);
    }
}

class Conserjeria implements ObservadorEmergencia {
    @Override
    public void detectarHumo(String ubicacion) {
        System.out.println("CONSERJERÍA: aviso de emergencia en " + ubicacion);
    }
}

class SensorHumo {
    private final String ubicacion;
    private final List<ObservadorEmergencia> observadores = new ArrayList<>();

    public SensorHumo(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public void suscribir(ObservadorEmergencia observador) {
        observadores.add(observador);
    }

    public void detectar() {
        System.out.println("¡Humo detectado en " + ubicacion + "!");
        for (ObservadorEmergencia observador : observadores) {
            observador.detectarHumo(ubicacion);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        SensorHumo sensorPlantaBaja = new SensorHumo("Planta baja");
        SensorHumo sensorSegundoPiso = new SensorHumo("Segundo piso");

        ObservadorEmergencia central = new CentralAlarmas();
        ObservadorEmergencia rociadores = new SistemaRociadores();
        ObservadorEmergencia conserjeria = new Conserjeria();

        sensorPlantaBaja.suscribir(central);
        sensorPlantaBaja.suscribir(rociadores);
        sensorPlantaBaja.suscribir(conserjeria);

        sensorSegundoPiso.suscribir(central);
        sensorSegundoPiso.suscribir(rociadores);

        sensorPlantaBaja.detectar();
        sensorSegundoPiso.detectar();
    }
}
