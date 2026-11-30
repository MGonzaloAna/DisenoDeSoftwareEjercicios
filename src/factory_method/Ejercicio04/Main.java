package factory_method.Ejercicio04;

// 1. Interfaz de Producto
interface ExportadorReporte {
    void exportar(double totalBalance);
}

// 2. Productos Concretos
class ExportadorPDF implements ExportadorReporte {
    @Override
    public void exportar(double totalBalance) {
        System.out.println("  ↳ [EXPORTADOR PDF] Generando archivo PDF con gráficos de balance general. Total: $" + totalBalance);
    }
}

class ExportadorCSV implements ExportadorReporte {
    @Override
    public void exportar(double totalBalance) {
        System.out.println("  ↳ [EXPORTADOR CSV] Exportando tabla delimitada por comas (CSV). Total: $" + totalBalance);
    }
}

// 3. Creador Abstracto
abstract class ReporteFactory {
    public abstract ExportadorReporte crearExportador();

    public void generarReporte(double totalBalance) {
        if (totalBalance < 0) {
            throw new IllegalArgumentException("El balance contable no puede ser negativo.");
        }
        System.out.println("  ↳ [Validación] Comprobando balance contable ($" + totalBalance + ") -> OK");
        ExportadorReporte exportador = crearExportador();
        exportador.exportar(totalBalance);
    }
}

// 4. Creadores Concretos
class PDFReporteFactory extends ReporteFactory {
    @Override
    public ExportadorReporte crearExportador() {
        return new ExportadorPDF();
    }
}

class CSVReporteFactory extends ReporteFactory {
    @Override
    public ExportadorReporte crearExportador() {
        return new ExportadorCSV();
    }
}

// 5. Clase de Ejecución
public class Main {
    public static void main(String[] args) {
        double balance = 45000.0;

        System.out.println("[CONTABILIDAD] Generando reporte financiero en PDF...");
        ReporteFactory factoryPDF = new PDFReporteFactory();
        factoryPDF.generarReporte(balance);

        System.out.println("\n[CONTABILIDAD] Generando reporte financiero en CSV...");
        ReporteFactory factoryCSV = new CSVReporteFactory();
        factoryCSV.generarReporte(balance);
    }
}
