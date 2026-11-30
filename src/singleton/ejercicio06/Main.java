package singleton.ejercicio06;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Creacion de vistas (todas leen el mismo gestor) ---");
        new Vista("Editor");
        new Vista("Barra lateral");
        new Vista("Ajustes");

        System.out.println("\n--- El usuario cambia a tema OSCURO ---");
        ThemeManager.getInstance().setTheme(Theme.OSCURO);

        System.out.println("\n--- Consulta desde otra ventana ---");
        ThemeManager otraVentana = ThemeManager.getInstance();
        System.out.println("Tema actual visto por la ventana secundaria: " + otraVentana.getTheme());
        System.out.println("Misma instancia: " + (otraVentana == ThemeManager.getInstance()));

        System.out.println("\n--- Cambio controlado de un color ---");
        ThemeManager.getInstance().setColor(Theme.OSCURO, "acento", "#ff6d00");

        System.out.println("\n--- Proteccion del estado ---");
        try {
            ThemeManager.getInstance().setColor(Theme.OSCURO, "fondo", "rojo");
        } catch (IllegalArgumentException e) {
            System.out.println("Rechazado: " + e.getMessage());
        }
        try {
            ThemeManager.getInstance().getColores().put("fondo", "#000000");
        } catch (UnsupportedOperationException e) {
            System.out.println("Modificar la paleta desde afuera fue bloqueado: UnsupportedOperationException");
        }

        System.out.println("\n--- Alternar de vuelta ---");
        ThemeManager.getInstance().alternar();
    }
}
