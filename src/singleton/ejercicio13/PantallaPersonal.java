package singleton.ejercicio13;

/** Pantalla del personal: da de alta y modifica libros. No guarda ninguna lista propia. */
public class PantallaPersonal {
    private final BookCatalog catalogo = BookCatalog.getInstance();

    public void incorporar(String codigo, String titulo, String autor, int ejemplares) {
        catalogo.agregar(codigo, titulo, autor, ejemplares);
        System.out.println("[Personal] Incorporado " + codigo + " - " + titulo);
    }

    public boolean actualizar(String codigo, int ejemplares) {
        return catalogo.actualizarEjemplares(codigo, ejemplares);
    }

    public BookCatalog getCatalogo() { return catalogo; }
}
