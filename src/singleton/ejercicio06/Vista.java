package singleton.ejercicio06;

import java.util.Map;

/** Simula un componente grafico (editor, barra lateral, ventana de ajustes...). */
public final class Vista implements ThemeListener {
    private final String nombre;

    public Vista(String nombre) {
        this.nombre = nombre;
        ThemeManager gestor = ThemeManager.getInstance();
        gestor.registrar(this);
        pintar(gestor.getTheme(), gestor.getColores(), "inicializada");
    }

    @Override
    public void onThemeChanged(Theme tema, Map<String, String> colores) {
        pintar(tema, colores, "repintada");
    }

    private void pintar(Theme tema, Map<String, String> c, String accion) {
        System.out.printf("[%-16s] %-11s tema=%-6s fondo=%s texto=%s acento=%s%n",
                nombre, accion, tema, c.get("fondo"), c.get("texto"), c.get("acento"));
    }
}
