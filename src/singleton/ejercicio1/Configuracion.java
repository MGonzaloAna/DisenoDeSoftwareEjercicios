package singleton.ejercicio1;

import java.util.HashMap;
import java.util.Map;

public class Configuracion {
    // 1. Atributo estático privado que guarda la única instancia
    private static Configuracion instancia;

    // Diccionario simple para los parámetros clave-valor
    private Map<String, String> parametros;

    // 2. Constructor PRIVADO
    private Configuracion() {
        parametros = new HashMap<>();
        parametros.put("appName", "FG Caps App");
        parametros.put("version", "1.0.0");
        parametros.put("puerto", "8080");
        System.out.println("-> Cargando parámetros de configuración por única vez...");
    }

    // 3. Método estático público para obtener la instancia única
    public static Configuracion getInstancia() {
        if (instancia == null) {
            instancia = new Configuracion();
        }
        return instancia;
    }

    public String getParametro(String clave) {
        return parametros.get(clave);
    }
}