package singleton.ejercicio11;

public class ModuloConsultas {
    private final LibraryConfig config = LibraryConfig.getInstance();

    public String resumen() {
        return config.getNombre() + " | max " + config.getMaxLibrosPorSocio()
                + " libros por socio | devolucion en " + config.getPlazoDevolucionDias() + " dias";
    }

    public LibraryConfig getConfig() { return config; }
}
