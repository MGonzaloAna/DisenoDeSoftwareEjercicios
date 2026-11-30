package singleton.ejercicio12;

/** Representa a un sector de la biblioteca que anota sus actividades en el registro comun. */
public class ModuloSector {
    private final Sector sector;
    private final ActivityLog registro = ActivityLog.getInstance();

    public ModuloSector(Sector sector) {
        this.sector = sector;
    }

    public void registrar(String descripcion) {
        registro.registrar(sector, descripcion);
    }

    public ActivityLog getRegistro() { return registro; }
}
