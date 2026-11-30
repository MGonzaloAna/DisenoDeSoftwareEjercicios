package singleton.ejercicio12;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/** Actividad inmutable: fecha y hora, sector y descripcion. */
public record Actividad(LocalDateTime fechaHora, Sector sector, String descripcion) {
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public String toString() {
        return String.format("[%s] %-15s %s", fechaHora.format(FMT), sector, descripcion);
    }
}
