package singleton.ejercicio06;

import java.util.Collections;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Pattern;

/**
 * Gestor de temas Singleton: un unico estado visual para todas las vistas.
 * Los colores son privados y solo se modifican mediante setColor (con validacion).
 */
public final class ThemeManager {

    private static final Pattern HEX = Pattern.compile("^#[0-9A-Fa-f]{6}$");

    private static final class Holder {
        private static final ThemeManager INSTANCE = new ThemeManager();
    }

    private final Map<Theme, Map<String, String>> paletas = new EnumMap<>(Theme.class);
    private final List<ThemeListener> escuchas = new CopyOnWriteArrayList<>();
    private Theme actual = Theme.CLARO;

    private ThemeManager() {
        Map<String, String> claro = new LinkedHashMap<>();
        claro.put("fondo", "#FFFFFF");
        claro.put("texto", "#222222");
        claro.put("acento", "#1A73E8");
        Map<String, String> oscuro = new LinkedHashMap<>();
        oscuro.put("fondo", "#1E1E1E");
        oscuro.put("texto", "#EEEEEE");
        oscuro.put("acento", "#8AB4F8");
        paletas.put(Theme.CLARO, claro);
        paletas.put(Theme.OSCURO, oscuro);
    }

    public static ThemeManager getInstance() {
        return Holder.INSTANCE;
    }

    public void registrar(ThemeListener escucha) {
        escuchas.add(escucha);
    }

    public synchronized Theme getTheme() {
        return actual;
    }

    public void setTheme(Theme nuevo) {
        Map<String, String> colores;
        synchronized (this) {
            if (nuevo == null) throw new IllegalArgumentException("El tema no puede ser nulo");
            if (nuevo == actual) return;
            actual = nuevo;
            colores = copiaSoloLectura(paletas.get(actual));
        }
        notificar(nuevo, colores);
    }

    public void alternar() {
        setTheme(getTheme() == Theme.CLARO ? Theme.OSCURO : Theme.CLARO);
    }

    public synchronized String getColor(String elemento) {
        return paletas.get(actual).get(elemento);
    }

    /** Copia de solo lectura de la paleta activa. */
    public synchronized Map<String, String> getColores() {
        return copiaSoloLectura(paletas.get(actual));
    }

    /** Unica via para cambiar un color: valida el elemento y el formato #RRGGBB. */
    public void setColor(Theme tema, String elemento, String hex) {
        Map<String, String> notificar = null;
        synchronized (this) {
            Map<String, String> paleta = paletas.get(tema);
            if (paleta == null || !paleta.containsKey(elemento)) {
                throw new IllegalArgumentException("Elemento desconocido: " + elemento);
            }
            if (hex == null || !HEX.matcher(hex).matches()) {
                throw new IllegalArgumentException("Color invalido (use #RRGGBB): " + hex);
            }
            paleta.put(elemento, hex.toUpperCase());
            if (tema == actual) notificar = copiaSoloLectura(paleta);
        }
        if (notificar != null) notificar(tema, notificar);
    }

    private void notificar(Theme tema, Map<String, String> colores) {
        for (ThemeListener e : escuchas) e.onThemeChanged(tema, colores);
    }

    private static Map<String, String> copiaSoloLectura(Map<String, String> origen) {
        return Collections.unmodifiableMap(new LinkedHashMap<>(origen)); // conserva el orden
    }
}
