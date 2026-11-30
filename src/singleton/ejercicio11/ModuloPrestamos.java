package singleton.ejercicio11;

import java.time.LocalDate;

public class ModuloPrestamos {
    private final LibraryConfig config = LibraryConfig.getInstance();

    public boolean puedePrestar(int librosActualesDelSocio) {
        return librosActualesDelSocio < config.getMaxLibrosPorSocio();
    }

    public LocalDate fechaDevolucion(LocalDate hoy) {
        return hoy.plusDays(config.getPlazoDevolucionDias());
    }

    public LibraryConfig getConfig() { return config; }
}
