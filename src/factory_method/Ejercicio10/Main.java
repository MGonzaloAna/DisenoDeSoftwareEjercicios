package factory_method.Ejercicio10;

// 1. Interfaz de Producto
interface ComprobanteFiscal {
    String getJurisdiccion();
    String getCodigoAutorizacion();
    String getIdentificadorFiscal();
    double getTotal();
}

// 2. Productos Concretos
class FacturaArgentina implements ComprobanteFiscal {
    private String cae;
    private String cuit;
    private double total;

    public FacturaArgentina(String cae, String cuit, double total) {
        this.cae = cae;
        this.cuit = cuit;
        this.total = total;
    }

    @Override public String getJurisdiccion() { return "Argentina"; }
    @Override public String getCodigoAutorizacion() { return cae; }
    @Override public String getIdentificadorFiscal() { return cuit; }
    @Override public double getTotal() { return total; }
}

// 3. Creador Abstracto
abstract class FiscalFactory {
    public abstract ComprobanteFiscal crearComprobante(String codigo, String idFiscal, double total);

    public ComprobanteFiscal emitirComprobanteLegal(String idFiscal, double total) {
        if (idFiscal == null || idFiscal.trim().length() < 8) {
            System.out.println("  ↳ ❌ [ERROR FISCAL] Imposible emitir factura: El identificador fiscal de la jurisdicción no es válido.");
            return null;
        }

        System.out.println("  ↳ [Validación Fiscal] CUIT " + idFiscal + " validado correctamente.");
        String cae = "74192837491023";
        System.out.println("  ↳ [Firma Digital] Generando token CAE con firma criptográfica PKCS#7...");

        ComprobanteFiscal comp = crearComprobante(cae, idFiscal, total);
        System.out.printf("↳ [COMPROBANTE AFIP - %s] Tipo: Factura A | CAE: %s | CUIT: %s | Total: $%.2f",
                comp.getJurisdiccion().toUpperCase(), comp.getCodigoAutorizacion(), comp.getIdentificadorFiscal(), comp.getTotal());
        return comp;
    }
}

// 4. Creadores Concretos
class ArgentinaFiscalFactory extends FiscalFactory {
    @Override
    public ComprobanteFiscal crearComprobante(String codigo, String idFiscal, double total) {
        return new FacturaArgentina(codigo, idFiscal, total);
    }
}

// 5. Clase de Ejecución
public class Main {
    public static void main(String[] args) {
        System.out.println("🏛️ [AFIP / IMPUESTOS] Generando comprobante fiscal para Argentina...");
        FiscalFactory afipFactory = new ArgentinaFiscalFactory();
        afipFactory.emitirComprobanteLegal("30-71123456-8", 125000.0);

        System.out.println("[AFIP / IMPUESTOS] Intentando emitir comprobante con CUIT inválido...");
        afipFactory.emitirComprobanteLegal("123", 125000.0);
    }
}
