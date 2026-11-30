package singleton.ejercicio11;

/** Configuracion general de la biblioteca: una unica instancia compartida por todos los modulos. */
public final class LibraryConfig {

    // Instancia creada una sola vez al cargar la clase (Singleton basico).
    private static final LibraryConfig INSTANCIA = new LibraryConfig();

    private String nombre = "Biblioteca Central";
    private int maxLibrosPorSocio = 3;
    private int plazoDevolucionDias = 14;

    // Constructor privado: impide hacer "new LibraryConfig()" desde el codigo cliente.
    private LibraryConfig() { }

    public static LibraryConfig getInstance() {
        return INSTANCIA;
    }

    public synchronized String getNombre() { return nombre; }
    public synchronized int getMaxLibrosPorSocio() { return maxLibrosPorSocio; }
    public synchronized int getPlazoDevolucionDias() { return plazoDevolucionDias; }

    public synchronized void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        this.nombre = nombre.trim();
    }

    public synchronized void setMaxLibrosPorSocio(int max) {
        if (max <= 0) throw new IllegalArgumentException("El maximo de libros debe ser mayor a cero");
        this.maxLibrosPorSocio = max;
    }

    public synchronized void setPlazoDevolucionDias(int dias) {
        if (dias <= 0) throw new IllegalArgumentException("El plazo de devolucion debe ser mayor a cero");
        this.plazoDevolucionDias = dias;
    }
}
