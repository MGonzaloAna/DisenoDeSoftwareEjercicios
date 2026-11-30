package factory_method.Ejercicio01;

// 1. Interfaz de Producto
interface Documento {
    void abrir();
}

// 2. Productos Concretos
class DocumentoTextoPlano implements Documento {
    @Override
    public void abrir() {
        System.out.println("  ↳ [Texto Plano] Abriendo archivo .txt -> Contenido en caracteres estándar ASCII/UTF-8.");
    }
}

class DocumentoTextoEnriquecido implements Documento {
    @Override
    public void abrir() {
        System.out.println("  ↳ [Texto Enriquecido] Abriendo archivo .rtf -> Soporte para negrita, cursiva y fuentes personalizadas.");
    }
}

// 3. Creador Abstracto (Factory Method)
abstract class DocumentoFactory {
    public abstract Documento crearDocumento();

    public void abrirDocumento() {
        Documento doc = crearDocumento();
        doc.abrir();
    }
}

// 4. Creadores Concretos
class TextoPlanoDocumentoFactory extends DocumentoFactory {
    @Override
    public Documento crearDocumento() {
        return new DocumentoTextoPlano();
    }
}

class TextoEnriquecidoDocumentoFactory extends DocumentoFactory {
    @Override
    public Documento crearDocumento() {
        return new DocumentoTextoEnriquecido();
    }
}

// 5. Clase de Ejecución
public class Main {
    public static void main(String[] args) {
        System.out.println("📄 [DOCUMENTO] Abriendo documento mediante TextoPlanoDocumentoFactory...");
        DocumentoFactory factoryPlano = new TextoPlanoDocumentoFactory();
        factoryPlano.abrirDocumento();

        System.out.println("[DOCUMENTO] Abriendo documento mediante TextoEnriquecidoDocumentoFactory...");
        DocumentoFactory factoryEnriquecido = new TextoEnriquecidoDocumentoFactory();
        factoryEnriquecido.abrirDocumento();
    }
}
