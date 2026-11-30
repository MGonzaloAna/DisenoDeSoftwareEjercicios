package singleton.ejercicio16;

import java.time.LocalTime;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Configuracion general del hospital con INICIALIZACION DIFERIDA:
 * la instancia no existe hasta que alguien la pide por primera vez.
 */
public final class HospitalConfig {

    private static volatile HospitalConfig instancia;
    private static final AtomicInteger CREADAS = new AtomicInteger();   // solo para demostrar

    private String nombre = "Hospital San Martin";
    private LocalTime apertura = LocalTime.of(8, 0);
    private LocalTime cierre = LocalTime.of(18, 0);
    private int duracionTurnoMin = 20;

    private HospitalConfig() {
        CREADAS.incrementAndGet();
        System.out.println("[HospitalConfig] Creando instancia (primera solicitud)...");
    }

    public static HospitalConfig getInstance() {
        if (instancia == null) {                       // 1.a comprobacion, sin bloquear
            synchronized (HospitalConfig.class) {
                if (instancia == null) {               // 2.a comprobacion, bloqueado
                    instancia = new HospitalConfig();
                }
            }
        }
        return instancia;
    }

    public static int getInstanciasCreadas() {
        return CREADAS.get();
    }

    public synchronized String getNombre() { return nombre; }
    public synchronized LocalTime getApertura() { return apertura; }
    public synchronized LocalTime getCierre() { return cierre; }
    public synchronized int getDuracionTurnoMin() { return duracionTurnoMin; }

    public synchronized void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("El nombre no puede estar vacio");
        this.nombre = nombre.trim();
    }

    /** Apertura y cierre se cambian juntos para no pasar por un estado invalido. */
    public synchronized void setHorario(LocalTime apertura, LocalTime cierre) {
        if (apertura == null || cierre == null) throw new IllegalArgumentException("Horario obligatorio");
        if (!cierre.isAfter(apertura)) {
            throw new IllegalArgumentException("El cierre (" + cierre + ") debe ser posterior a la apertura (" + apertura + ")");
        }
        this.apertura = apertura;
        this.cierre = cierre;
    }

    public synchronized void setDuracionTurnoMin(int minutos) {
        if (minutos <= 0) throw new IllegalArgumentException("La duracion del turno debe ser positiva");
        this.duracionTurnoMin = minutos;
    }
}
