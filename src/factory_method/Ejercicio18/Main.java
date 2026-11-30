package factory_method.Ejercicio18;

// 1. Interfaz de Producto
interface DataImporter {
    void importar(String rutaArchivo);
}

// 2. Productos Concretos
class CsvImporter implements DataImporter {
    @Override
    public void importar(String rutaArchivo) {
        System.out.println("  ↳ [Importador CSV] Parseando filas delimitadas por comas en '" + rutaArchivo + "'");
    }
}

class JsonImporter implements DataImporter {
    @Override
    public void importar(String rutaArchivo) {
        System.out.println("  ↳ [Importador JSON] Parseando objeto clave-valor desde '" + rutaArchivo + "'");
    }
}

class XmlImporter implements DataImporter {
    @Override
    public void importar(String rutaArchivo) {
        System.out.println("  ↳ [Importador XML] Parseando árbol de etiquetas desde '" + rutaArchivo + "'");
    }
}

// 3. Creador Abstracto
abstract class ImporterFactory {
    public abstract DataImporter crearImportador();

    public void procesarArchivo(String ruta) {
        DataImporter importer = crearImportador();
        importer.importar(ruta);
    }
}

// 4. Creadores Concretos
class CsvImporterFactory extends ImporterFactory {
    @Override public DataImporter crearImportador() { return new CsvImporter(); }
}

class JsonImporterFactory extends ImporterFactory {
    @Override public DataImporter crearImportador() { return new JsonImporter(); }
}

class XmlImporterFactory extends ImporterFactory {
    @Override public DataImporter crearImportador() { return new XmlImporter(); }
}

// 5. Clase de Ejecución
public class Main {
    public static void main(String[] args) {
        System.out.println("🔄 [REFACTOR] Procesando archivo mediante CsvImporterFactory...");
        ImporterFactory csvFactory = new CsvImporterFactory();
        csvFactory.procesarArchivo("datos.csv");

        System.out.println("[REFACTOR] Procesando archivo mediante JsonImporterFactory...");
        ImporterFactory jsonFactory = new JsonImporterFactory();
        jsonFactory.procesarArchivo("datos.json");
    }
}
