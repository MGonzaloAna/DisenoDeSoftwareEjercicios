package singleton.ejercicio13;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** Catalogo unico compartido por todas las pantallas. La coleccion esta encapsulada. */
public final class BookCatalog {

    private static final class Holder {
        private static final BookCatalog INSTANCE = new BookCatalog();
    }

    private final Map<String, Book> libros = new LinkedHashMap<>();

    private BookCatalog() { }

    public static BookCatalog getInstance() {
        return Holder.INSTANCE;
    }

    public synchronized void agregar(String codigo, String titulo, String autor, int ejemplares) {
        if (codigo == null || codigo.isBlank()) throw new IllegalArgumentException("El codigo no puede estar vacio");
        if (libros.containsKey(codigo)) throw new IllegalArgumentException("Codigo duplicado: " + codigo);
        if (titulo == null || titulo.isBlank()) throw new IllegalArgumentException("El titulo no puede estar vacio");
        if (autor == null || autor.isBlank()) throw new IllegalArgumentException("El autor no puede estar vacio");
        if (ejemplares < 0) throw new IllegalArgumentException("Los ejemplares no pueden ser negativos");
        libros.put(codigo, new Book(codigo, titulo.trim(), autor.trim(), ejemplares));
    }

    /** Devuelve false si el codigo no existe. */
    public synchronized boolean actualizarEjemplares(String codigo, int cantidad) {
        if (cantidad < 0) throw new IllegalArgumentException("Los ejemplares no pueden ser negativos");
        Book actual = libros.get(codigo);
        if (actual == null) return false;
        libros.put(codigo, new Book(actual.codigo(), actual.titulo(), actual.autor(), cantidad));
        return true;
    }

    /** Busca por titulo o autor, sin distinguir mayusculas. */
    public synchronized List<Book> buscar(String texto) {
        if (texto == null || texto.isBlank()) throw new IllegalArgumentException("Indique un texto de busqueda");
        String t = texto.toLowerCase(Locale.ROOT);
        List<Book> res = new ArrayList<>();
        for (Book b : libros.values()) {
            if (b.titulo().toLowerCase(Locale.ROOT).contains(t) || b.autor().toLowerCase(Locale.ROOT).contains(t)) {
                res.add(b);
            }
        }
        return List.copyOf(res);
    }

    public synchronized List<Book> listar() {
        return List.copyOf(libros.values());
    }
}
