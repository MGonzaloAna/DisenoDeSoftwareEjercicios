package factory_method.Ejercicio12;

// 1. Interfaz de Producto
interface Almacenamiento {
    void guardar(String nombreArchivo);
    void recuperar(String nombreArchivo);
}

// 2. Productos Concretos
class AlmacenamientoLocal implements Almacenamiento {
    @Override
    public void guardar(String nombreArchivo) {
        System.out.println("  ↳ [Storage Local] Guardando '" + nombreArchivo + "' en disco local /var/data/");
    }

    @Override
    public void recuperar(String nombreArchivo) {
        System.out.println("  ↳ [Storage Local] Recuperando '" + nombreArchivo + "' desde disco local.");
    }
}

class AlmacenamientoNube implements Almacenamiento {
    @Override
    public void guardar(String nombreArchivo) {
        System.out.println("  ↳ [Storage Nube] Guardando '" + nombreArchivo + "' en bucket AWS S3 /media/");
    }

    @Override
    public void recuperar(String nombreArchivo) {
        System.out.println("  ↳ [Storage Nube] Recuperando '" + nombreArchivo + "' mediante URL firmada S3.");
    }
}

// 3. Creador Abstracto
abstract class AlmacenamientoFactory {
    public abstract Almacenamiento crearAlmacenamiento();
}

// 4. Creadores Concretos
class AlmacenamientoLocalFactory extends AlmacenamientoFactory {
    @Override
    public Almacenamiento crearAlmacenamiento() {
        return new AlmacenamientoLocal();
    }
}

class AlmacenamientoNubeFactory extends AlmacenamientoFactory {
    @Override
    public Almacenamiento crearAlmacenamiento() {
        return new AlmacenamientoNube();
    }
}

// 5. Clase de Ejecución
public class Main {
    public static void main(String[] args) {
        System.out.println("💾 [STORAGE] Inicializando almacenamiento local...");
        AlmacenamientoFactory factoryLocal = new AlmacenamientoLocalFactory();
        Almacenamiento storageLocal = factoryLocal.crearAlmacenamiento();
        storageLocal.guardar("foto_perfil.png");
        storageLocal.recuperar("foto_perfil.png");

        System.out.println("[STORAGE] Inicializando almacenamiento en la nube...");
        AlmacenamientoFactory factoryNube = new AlmacenamientoNubeFactory();
        Almacenamiento storageNube = factoryNube.crearAlmacenamiento();
        storageNube.guardar("video_demo.mp4");
        storageNube.recuperar("video_demo.mp4");
    }
}
