package singleton.ejercicio13;

import java.util.List;

/** Pantalla de consulta: solo lee del mismo catalogo. */
public class PantallaConsulta {
    private final BookCatalog catalogo = BookCatalog.getInstance();

    public void mostrar(String titulo, List<Book> libros) {
        System.out.println("[Consulta] " + titulo + " (" + libros.size() + "):");
        libros.forEach(b -> System.out.println("   " + b.resumen()));
    }

    public List<Book> buscar(String texto) { return catalogo.buscar(texto); }
    public List<Book> listar() { return catalogo.listar(); }
    public BookCatalog getCatalogo() { return catalogo; }
}
