package singleton.ejercicio18;

import java.time.LocalDate;

/** Sector (deposito, consultorios o laboratorio) que opera sobre el mismo libro de movimientos. */
public class ModuloSector {
    private final Sector sector;
    private final SupplyLedger libro = SupplyLedger.getInstance();

    public ModuloSector(Sector sector) {
        this.sector = sector;
    }

    public void entrada(String codigo, int cantidad, LocalDate fecha) {
        libro.registrar(codigo, TipoMovimiento.ENTRADA, cantidad, sector, fecha);
    }

    public void salida(String codigo, int cantidad, LocalDate fecha) {
        libro.registrar(codigo, TipoMovimiento.SALIDA, cantidad, sector, fecha);
    }

    public SupplyLedger getLibro() { return libro; }
}
