package singleton.ejercicio04;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Cache en memoria Singleton con inicializacion perezosa (lazy) y capacidad limitada (LRU).
 * El mapa interno es privado: solo se accede a traves de los metodos de la clase.
 */
public final class CacheService {

    private static final int CAPACIDAD_MAXIMA = 3;

    // volatile + double-checked locking: crea la instancia solo en la primera solicitud.
    private static volatile CacheService instancia;

    private final Map<String, UserProfile> almacen;

    private CacheService() {
        System.out.println("[CacheService] Inicializando cache (primera solicitud)...");
        // accessOrder=true -> el menos usado recientemente queda al inicio (politica LRU)
        this.almacen = new LinkedHashMap<>(16, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<String, UserProfile> masAntiguo) {
                boolean excede = size() > CAPACIDAD_MAXIMA;
                if (excede) {
                    System.out.println("[CacheService] Capacidad maxima: se desaloja '"
                            + masAntiguo.getKey() + "'");
                }
                return excede;
            }
        };
    }

    public static CacheService getInstance() {
        if (instancia == null) {
            synchronized (CacheService.class) {
                if (instancia == null) {
                    instancia = new CacheService();
                }
            }
        }
        return instancia;
    }

    /** Guarda un perfil nuevo. Devuelve true si la clave no existia. */
    public synchronized boolean guardar(String clave, UserProfile perfil) {
        validarClave(clave);
        if (perfil == null) throw new IllegalArgumentException("El perfil no puede ser nulo");
        return almacen.put(clave, perfil) == null;
    }

    /** Actualiza solo si la clave ya existe (validacion interna). */
    public synchronized boolean actualizar(String clave, UserProfile perfil) {
        validarClave(clave);
        if (!almacen.containsKey(clave)) return false;
        almacen.put(clave, perfil);
        return true;
    }

    public synchronized Optional<UserProfile> obtener(String clave) {
        validarClave(clave);
        return Optional.ofNullable(almacen.get(clave));
    }

    public synchronized boolean existe(String clave) {
        validarClave(clave);
        return almacen.containsKey(clave);
    }

    public synchronized boolean eliminar(String clave) {
        validarClave(clave);
        return almacen.remove(clave) != null;
    }

    public synchronized int tamano() {
        return almacen.size();
    }

    /** Copia inmutable de las claves: modificarla no afecta a la cache real. */
    public synchronized List<String> claves() {
        return List.copyOf(almacen.keySet());
    }

    private void validarClave(String clave) {
        if (clave == null || clave.isBlank()) {
            throw new IllegalArgumentException("La clave no puede ser nula ni vacia");
        }
    }
}
