package singleton.ejercicio16;

public class Consultorio {
    private final HospitalConfig config = HospitalConfig.getInstance();

    public String agenda() {
        return config.getNombre() + " | horario " + config.getApertura() + "-" + config.getCierre()
                + " | turnos de " + config.getDuracionTurnoMin() + " min";
    }

    public HospitalConfig getConfig() { return config; }
}
