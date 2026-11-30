package factory_method.Ejercicio08;

// 1. Interfaz de Producto
interface Compresor {
    void comprimir(String[] archivos);
}

// 2. Productos Concretos
class CompresorZIP implements Compresor {
    @Override
    public void comprimir(String[] archivos) {
        System.out.println("  ↳ [Compresor ZIP] Empaquetando y comprimiendo archivos en paquete .zip con algoritmo Deflate.");
    }
}

class CompresorTAR implements Compresor {
    @Override
    public void comprimir(String[] archivos) {
        System.out.println("  ↳ [Compresor TAR] Empaquetando archivos en contenedor .tar sin compresión adicional.");
    }
}

// 3. Creador Abstracto
abstract class CompresorFactory {
    public abstract Compresor crearCompresor();

    public void procesarCompresion(String[] archivos) {
        Compresor compresor = crearCompresor();
        compresor.comprimir(archivos);
    }
}

// 4. Creadores Concretos
class ZipCompressorFactory extends CompresorFactory {
    @Override public Compresor crearCompresor() { return new CompresorZIP(); }
}

class TarCompressorFactory extends CompresorFactory {
    @Override public Compresor crearCompresor() { return new CompresorTAR(); }
}

// 5. Clase de Ejecución
public class Main {
    public static void main(String[] args) {
        String[] listaArchivos = {"documento.docx", "imagen.png", "datos.xlsx"};

        System.out.println("📦 [COMPRESIÓN] Comprimiendo archivos mediante ZipCompressorFactory...");
        CompresorFactory factoryZip = new ZipCompressorFactory();
        factoryZip.procesarCompresion(listaArchivos);

        System.out.println("[COMPRESIÓN] Comprimiendo archivos mediante TarCompressorFactory...");
        CompresorFactory factoryTar = new TarCompressorFactory();
        factoryTar.procesarCompresion(listaArchivos);
    }
}
