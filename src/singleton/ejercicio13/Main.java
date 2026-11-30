package singleton.ejercicio13;

public class Main {
    public static void main(String[] args) {
        PantallaPersonal personal = new PantallaPersonal();
        PantallaConsulta consulta = new PantallaConsulta();

        System.out.println("Ambas pantallas usan el mismo catalogo: "
                + (personal.getCatalogo() == consulta.getCatalogo()));

        System.out.println("\n--- Catalogo vacio al inicio ---");
        consulta.mostrar("Catalogo completo", consulta.listar());

        System.out.println("\n--- El personal incorpora libros ---");
        personal.incorporar("L-001", "Cien anos de soledad", "Gabriel Garcia Marquez", 3);
        personal.incorporar("L-002", "Ficciones", "Jorge Luis Borges", 2);
        personal.incorporar("L-003", "El Aleph", "Jorge Luis Borges", 4);
        personal.incorporar("L-004", "Rayuela", "Julio Cortazar", 1);

        System.out.println("\n--- La consulta los ve de inmediato, sin recargar nada ---");
        consulta.mostrar("Catalogo completo", consulta.listar());
        consulta.mostrar("Busqueda 'borges'", consulta.buscar("borges"));
        consulta.mostrar("Busqueda 'soledad'", consulta.buscar("soledad"));
        consulta.mostrar("Busqueda 'xyz'", consulta.buscar("xyz"));

        System.out.println("\n--- Actualizacion de ejemplares ---");
        System.out.println("Actualizar L-004 a 6 ejemplares: " + personal.actualizar("L-004", 6));
        System.out.println("Actualizar L-999 (no existe): " + personal.actualizar("L-999", 2));
        consulta.mostrar("Busqueda 'rayuela'", consulta.buscar("rayuela"));

        System.out.println("\n--- Validaciones ---");
        intentar(() -> personal.incorporar("L-001", "Otro titulo", "Otro autor", 1));
        intentar(() -> personal.incorporar("L-005", "  ", "Alguien", 1));
        intentar(() -> personal.incorporar("L-006", "Libro raro", "Alguien", -2));
        System.out.println("Titulos en el catalogo: " + consulta.listar().size());
    }

    private static void intentar(Runnable accion) {
        try {
            accion.run();
        } catch (IllegalArgumentException e) {
            System.out.println("Rechazado: " + e.getMessage());
        }
    }
}
