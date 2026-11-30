package singleton.ejercicio13;

/** Libro inmutable. Para cambiar los ejemplares, el catalogo guarda un libro nuevo. */
public record Book(String codigo, String titulo, String autor, int ejemplares) {
    public String resumen() {
        return String.format("%-6s | %-22s | %-22s | ejemplares: %d", codigo, titulo, autor, ejemplares);
    }
}
