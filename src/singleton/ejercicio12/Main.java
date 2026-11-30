package singleton.ejercicio12;

public class Main {
    public static void main(String[] args) {
        ModuloSector prestamos = new ModuloSector(Sector.PRESTAMOS);
        ModuloSector devoluciones = new ModuloSector(Sector.DEVOLUCIONES);
        ModuloSector atencion = new ModuloSector(Sector.ATENCION_SOCIOS);

        System.out.println("--- Identidad ---");
        System.out.println("Los tres sectores usan el mismo registro: "
                + (prestamos.getRegistro() == devoluciones.getRegistro()
                && devoluciones.getRegistro() == atencion.getRegistro()));

        prestamos.registrar("Prestamo de 'Rayuela' al socio 101");
        atencion.registrar("Alta del socio 205");
        devoluciones.registrar("Devolucion de 'Ficciones' del socio 87");
        prestamos.registrar("Prestamo de 'El Aleph' al socio 205");
        atencion.registrar("Consulta de horarios del socio 150");
        devoluciones.registrar("Devolucion de 'Rayuela' del socio 101");
        prestamos.registrar("Prestamo de 'Ficciones' al socio 150");

        ActivityLog registro = ActivityLog.getInstance();

        System.out.println("\n--- Historial completo (orden de incorporacion) ---");
        registro.historial().forEach(System.out::println);

        System.out.println("\n--- Filtrado por sector: PRESTAMOS ---");
        registro.porSector(Sector.PRESTAMOS).forEach(System.out::println);

        System.out.println("\n--- Totales ---");
        System.out.println("Eventos registrados: " + registro.total());
        System.out.println("  PRESTAMOS: " + registro.porSector(Sector.PRESTAMOS).size());
        System.out.println("  DEVOLUCIONES: " + registro.porSector(Sector.DEVOLUCIONES).size());
        System.out.println("  ATENCION_SOCIOS: " + registro.porSector(Sector.ATENCION_SOCIOS).size());

        System.out.println("\n--- Proteccion de la coleccion interna ---");
        try {
            registro.historial().clear();
        } catch (UnsupportedOperationException e) {
            System.out.println("Modificar el historial desde una consulta fue bloqueado: UnsupportedOperationException");
        }
        System.out.println("Eventos tras el intento: " + registro.total());
    }
}
