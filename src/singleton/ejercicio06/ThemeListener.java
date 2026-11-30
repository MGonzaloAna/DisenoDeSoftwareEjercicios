package singleton.ejercicio06;

import java.util.Map;

/** Cualquier vista que quiera enterarse de los cambios de tema implementa esta interfaz. */
public interface ThemeListener {
    void onThemeChanged(Theme tema, Map<String, String> colores);
}
