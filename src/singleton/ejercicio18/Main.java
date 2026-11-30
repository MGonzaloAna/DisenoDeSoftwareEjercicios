package singleton.ejercicio18;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        ModuloSector deposito = new ModuloSector(Sector.DEPOSITO);
        ModuloSector consultorios = new ModuloSector(Sector.CONSULTORIOS);
        ModuloSector laboratorio = new ModuloSector(Sector.LABORATORIO);
        SupplyLedger libro = SupplyLedger.getInstance();

        System.out.println("Los tres sectores usan el mismo libro: "
                + (deposito.getLibro() == consultorios.getLibro() && consultorios.getLibro() == laboratorio.getLibro()));

        System.out.println("\n--- Registro de movimientos (saldos iniciales = entradas) ---");
        deposito.entrada("GASA-01", 100, LocalDate.of(2026, 11, 2));
        deposito.entrada("JER-05", 200, LocalDate.of(2026, 11, 2));
        laboratorio.entrada("REAC-09", 50, LocalDate.of(2026, 11, 3));
        consultorios.salida("JER-05", 30, LocalDate.of(2026, 11, 10));
        laboratorio.salida("REAC-09", 20, LocalDate.of(2026, 11, 12));
        deposito.entrada("GASA-01", 40, LocalDate.of(2026, 11, 15));
        consultorios.salida("GASA-01", 25, LocalDate.of(2026, 11, 18));
        libro.historial().forEach(m -> System.out.println(m.resumen()));

        System.out.println("\n--- Filtro por insumo: JER-05 ---");
        libro.porInsumo("JER-05").forEach(m -> System.out.println(m.resumen()));

        System.out.println("\n--- Filtro por sector: CONSULTORIOS ---");
        libro.porSector(Sector.CONSULTORIOS).forEach(m -> System.out.println(m.resumen()));

        System.out.println("\n--- Saldos ---");
        libro.saldos().forEach((codigo, saldo) -> System.out.printf("%-8s saldo = %d%n", codigo, saldo));

        System.out.println("\n--- Validaciones (el estado no cambia) ---");
        int antes = libro.historial().size();
        intentar(() -> laboratorio.salida("REAC-09", 100, LocalDate.of(2026, 11, 20)));
        intentar(() -> consultorios.entrada("JER-05", 0, LocalDate.of(2026, 11, 20)));
        intentar(() -> consultorios.salida("INS-XX", 5, LocalDate.of(2026, 11, 20)));
        System.out.println("Movimientos antes: " + antes + " | despues: " + libro.historial().size());
        System.out.println("Saldo de REAC-09 intacto: " + libro.saldo("REAC-09"));

        System.out.println("\n--- Los movimientos no se pueden editar ni borrar ---");
        try {
            libro.historial().remove(0);
        } catch (UnsupportedOperationException e) {
            System.out.println("Borrar un movimiento fue bloqueado: UnsupportedOperationException");
        }
    }

    private static void intentar(Runnable accion) {
        try {
            accion.run();
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Rechazado: " + e.getMessage());
        }
    }
}
