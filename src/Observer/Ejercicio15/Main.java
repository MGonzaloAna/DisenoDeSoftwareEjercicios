package Observer.Ejercicio15;

import java.util.ArrayList;
import java.util.List;

interface ObservadorLuz {
    void alCambiarLuminosidad(int nivelLux);
}

class SensorLuz {
    private List<ObservadorLuz> actuadores = new ArrayList<>();

    public void agregarActuador(ObservadorLuz obs) { actuadores.add(obs); }

    public void medirLuz(int lux) {
        System.out.println("\n☀️ [SENSOR] Nueva lectura de luz: " + lux + " Lux");
        for (ObservadorLuz obs : actuadores) {
            obs.alCambiarLuminosidad(lux);
        }
    }
}

class PersianasMotorizadas implements ObservadorLuz {
    @Override
    public void alCambiarLuminosidad(int nivelLux) {
        if (nivelLux > 800) {
            System.out.println("  ↳ [Persianas] Bajando persianas para bloquear luz intensa.");
        } else {
            System.out.println("  ↳ [Persianas] Subiendo persianas (Luz adecuada).");
        }
    }
}

class LucesInteriores implements ObservadorLuz {
    @Override
    public void alCambiarLuminosidad(int nivelLux) {
        if (nivelLux < 300) {
            System.out.println("  ↳ [Luces] Encendiendo luces interiores.");
        } else {
            System.out.println("  ↳ [Luces] Atenuando o apagando luces interiores.");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        SensorLuz sensor = new SensorLuz();
        sensor.agregarActuador(new PersianasMotorizadas());
        sensor.agregarActuador(new LucesInteriores());

        sensor.medirLuz(950);
        sensor.medirLuz(150);
    }
}
