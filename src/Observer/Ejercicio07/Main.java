package Observer.Ejercicio07;

import java.util.*;

enum Categoria {
    TECNOLOGIA, DEPORTES, ECONOMIA
}

class Noticia {
    private final String titulo;
    private final Categoria categoria;

    public Noticia(String titulo, Categoria categoria) {
        this.titulo = titulo;
        this.categoria = categoria;
    }

    public String getTitulo() {
        return titulo;
    }

    public Categoria getCategoria() {
        return categoria;
    }
}

interface ObservadorNoticia {
    void recibir(Noticia noticia);
}

class Usuario implements ObservadorNoticia {
    private final String nombre;

    public Usuario(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void recibir(Noticia noticia) {
        System.out.println(nombre + " recibió: " + noticia.getTitulo()
                + " [" + noticia.getCategoria() + "]");
    }
}

class PortalNoticias {
    private final Map<Categoria, List<ObservadorNoticia>> suscriptores =
            new EnumMap<>(Categoria.class);

    public PortalNoticias() {
        for (Categoria categoria : Categoria.values()) {
            suscriptores.put(categoria, new ArrayList<>());
        }
    }

    public void suscribir(Categoria categoria, ObservadorNoticia usuario) {
        suscriptores.get(categoria).add(usuario);
    }

    public void cancelar(Categoria categoria, ObservadorNoticia usuario) {
        suscriptores.get(categoria).remove(usuario);
    }

    public void publicar(Noticia noticia) {
        System.out.println("Nueva noticia: " + noticia.getTitulo());
        for (ObservadorNoticia usuario : suscriptores.get(noticia.getCategoria())) {
            usuario.recibir(noticia);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        PortalNoticias portal = new PortalNoticias();
        Usuario ana = new Usuario("Ana");
        Usuario juan = new Usuario("Juan");
        Usuario lucia = new Usuario("Lucía");

        portal.suscribir(Categoria.TECNOLOGIA, ana);
        portal.suscribir(Categoria.DEPORTES, juan);
        portal.suscribir(Categoria.TECNOLOGIA, lucia);
        portal.suscribir(Categoria.ECONOMIA, ana);

        portal.publicar(new Noticia("Nuevos avances en inteligencia artificial",
                Categoria.TECNOLOGIA));
        portal.publicar(new Noticia("El mercado cerró en alza", Categoria.ECONOMIA));
    }
}
