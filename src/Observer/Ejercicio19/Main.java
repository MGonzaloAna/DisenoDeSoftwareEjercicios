package Observer.Ejercicio19;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

enum Severidad { CRITICA, ADVERTENCIA, INFO }

interface ObservadorServidor {
    void procesarAlerta(Severidad severidad, String mensaje);
}

class BusEventosServidor {
    private Map<Severidad, List<ObservadorServidor>> suscriptores = new HashMap<>();

    public BusEventosServidor() {
        for (Severidad s : Severidad.values()) {
            suscriptores.put(s, new ArrayList<>());
        }
    }

    public void suscribir(Severidad severidad, ObservadorServidor obs) {
        suscriptores.get(severidad).add(obs);
    }

    public void publicar(Severidad severidad, String mensaje) {
        System.out.println("\n🖥️ [SERVER BUS] Evento " + severidad + ": " + mensaje);
        for (ObservadorServidor obs : suscriptores.get(severidad)) {
            try {
                obs.procesarAlerta(severidad, mensaje);
            } catch (Exception e) {
                System.out.println("  ↳ ❌ Error aislando observador fallido: " + e.getMessage());
            }
        }
    }
}

class ServicioContingencia implements ObservadorServidor {
    @Override
    public void procesarAlerta(Severidad severidad, String mensaje) {
        System.out.println("  ↳ [Contingencia] Ejecutando reinicio de microservicio por: " + mensaje);
    }
}

public class Main {
    public static void main(String[] args) {
        BusEventosServidor bus = new BusEventosServidor();
        bus.suscribir(Severidad.CRITICA, new ServicioContingencia());

        bus.publicar(Severidad.CRITICA, "CPU al 95% en Servidor Principal");
    }
}
