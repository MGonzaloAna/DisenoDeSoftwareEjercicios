package singleton.ejercicio16;

import java.time.Duration;

public class Recepcion {
    private final HospitalConfig config = HospitalConfig.getInstance();

    public long turnosPorDia() {
        long minutos = Duration.between(config.getApertura(), config.getCierre()).toMinutes();
        return minutos / config.getDuracionTurnoMin();
    }

    public String cartel() {
        return config.getNombre() + " atiende de " + config.getApertura() + " a " + config.getCierre()
                + " (" + turnosPorDia() + " turnos por dia)";
    }

    public HospitalConfig getConfig() { return config; }
}
