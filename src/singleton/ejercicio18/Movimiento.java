package singleton.ejercicio18;

import java.time.LocalDate;

/** Movimiento inmutable: una vez registrado no puede editarse. */
public record Movimiento(long id, String codigoInsumo, TipoMovimiento tipo, int cantidad,
                         Sector sector, LocalDate fecha) {
    public String resumen() {
        return String.format("#%02d | %s | %-8s | %-8s | %4d | %s", id, fecha, tipo, codigoInsumo, cantidad, sector);
    }
}
