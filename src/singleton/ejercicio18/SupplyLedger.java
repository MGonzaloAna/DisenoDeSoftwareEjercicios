package singleton.ejercicio18;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * Libro unico de movimientos de insumos. Solo se pueden AGREGAR movimientos:
 * no existen metodos para editar ni eliminar, y las consultas devuelven copias inmutables.
 */
public final class SupplyLedger {

    private static final class Holder {
        private static final SupplyLedger INSTANCE = new SupplyLedger();
    }

    private final List<Movimiento> movimientos = new ArrayList<>();
    private long siguienteId = 1;

    private SupplyLedger() { }

    public static SupplyLedger getInstance() {
        return Holder.INSTANCE;
    }

    /** El saldo inicial de un insumo se carga como un movimiento de ENTRADA. */
    public synchronized Movimiento registrar(String codigoInsumo, TipoMovimiento tipo, int cantidad,
                                             Sector sector, LocalDate fecha) {
        if (codigoInsumo == null || codigoInsumo.isBlank() || tipo == null || sector == null || fecha == null) {
            throw new IllegalArgumentException("Todos los datos del movimiento son obligatorios");
        }
        if (cantidad <= 0) throw new IllegalArgumentException("La cantidad debe ser positiva");
        if (tipo == TipoMovimiento.SALIDA) {
            int saldo = saldo(codigoInsumo);
            if (cantidad > saldo) {
                throw new IllegalStateException("Saldo insuficiente de " + codigoInsumo
                        + ": disponible " + saldo + ", solicitado " + cantidad);
            }
        }
        Movimiento m = new Movimiento(siguienteId++, codigoInsumo, tipo, cantidad, sector, fecha);
        movimientos.add(m);
        return m;
    }

    public synchronized int saldo(String codigoInsumo) {
        int saldo = 0;
        for (Movimiento m : movimientos) {
            if (m.codigoInsumo().equals(codigoInsumo)) {
                saldo += (m.tipo() == TipoMovimiento.ENTRADA) ? m.cantidad() : -m.cantidad();
            }
        }
        return saldo;
    }

    /** Saldos de todos los insumos, ordenados por codigo. */
    public synchronized Map<String, Integer> saldos() {
        Map<String, Integer> res = new TreeMap<>();
        for (Movimiento m : movimientos) {
            res.merge(m.codigoInsumo(), m.tipo() == TipoMovimiento.ENTRADA ? m.cantidad() : -m.cantidad(), Integer::sum);
        }
        return Collections.unmodifiableMap(res);
    }

    public synchronized List<Movimiento> historial() {
        return List.copyOf(movimientos);
    }

    public synchronized List<Movimiento> porInsumo(String codigoInsumo) {
        return movimientos.stream().filter(m -> m.codigoInsumo().equals(codigoInsumo)).toList();
    }

    public synchronized List<Movimiento> porSector(Sector sector) {
        return movimientos.stream().filter(m -> m.sector() == sector).toList();
    }
}
