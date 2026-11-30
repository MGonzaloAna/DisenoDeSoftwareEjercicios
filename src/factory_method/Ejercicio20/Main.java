package factory_method.Ejercicio20;

// 1. Interfaz de Producto
interface TituloPropiedad {
    String getJurisdiccion();
    String getIdentificadorDominio();
    String getTitular();
    String getFirmaDigital();
}

// 2. Productos Concretos
class TituloMendoza implements TituloPropiedad {
    private String dominio;
    private String titular;
    private String firma;

    public TituloMendoza(String dominio, String titular, String firma) {
        this.dominio = dominio;
        this.titular = titular;
        this.firma = firma;
    }

    @Override public String getJurisdiccion() { return "Mendoza"; }
    @Override public String getIdentificadorDominio() { return dominio; }
    @Override public String getTitular() { return titular; }
    @Override public String getFirmaDigital() { return firma; }
}

// 3. Creador Abstracto
abstract class NotariaFactory {
    public abstract TituloPropiedad crearTitulo(String dominio, String titular, String firma);

    public TituloPropiedad emitirTituloOficial(String dominio, String titular) {
        if (dominio == null || dominio.trim().isEmpty() || titular == null || titular.trim().isEmpty()) {
            System.out.println("  ↳ ❌ [ERROR NOTARIAL] Rechazo de emisión: Todos los datos legales de la jurisdicción son obligatorios.");
            return null;
        }

        System.out.println("  ↳ [Validación Notarial] Verificando DNI, Dominio y Matrícula...");
        String firmaDigital = "HASH-" + System.currentTimeMillis();
        System.out.println("  ↳ [Firma Digital] Generando hash RSA-256 notarial...");

        TituloPropiedad titulo = crearTitulo(dominio, titular, firmaDigital);
        System.out.println("  ↳ [TÍTULO OFICIAL - " + titulo.getJurisdiccion().toUpperCase() + "] Dominio: " +
                titulo.getIdentificadorDominio() + " | Titular: " + titulo.getTitular() +
                " | Hash Notarial: " + titulo.getFirmaDigital());
        return titulo;
    }
}

// 4. Creador Concreto
class NotariaMendozaFactory extends NotariaFactory {
    @Override
    public TituloPropiedad crearTitulo(String dominio, String titular, String firma) {
        return new TituloMendoza(dominio, titular, firma);
    }
}

// 5. Clase de Ejecución
public class Main {
    public static void main(String[] args) {
        System.out.println("🏛️ [SISTEMA NOTARIAL] Emitiendo título de propiedad bajo Jurisdicción Mendoza...");
        NotariaFactory notariaMendoza = new NotariaMendozaFactory();
        notariaMendoza.emitirTituloOficial("MAT-99481", "Gonzalo Berrocal");

        System.out.println("[SISTEMA NOTARIAL] Intentando emitir título con datos incompletos...");
        notariaMendoza.emitirTituloOficial("", "Gonzalo Berrocal");
    }
}
