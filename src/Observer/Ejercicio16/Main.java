package Observer.Ejercicio16;

import java.util.ArrayList;
import java.util.List;

interface ObservadorDivisa {
    void actualizarCotizacion(String divisa, double nuevoValor, double porcentajeVariacion);
}

class MercadoDivisas {
    private String divisa;
    private double valorActual;
    private List<ObservadorDivisa> paneles = new ArrayList<>();

    public MercadoDivisas(String divisa, double valorInicial) {
        this.divisa = divisa;
        this.valorActual = valorInicial;
    }

    public void agregarPanel(ObservadorDivisa panel) { paneles.add(panel); }

    public void actualizarValor(double nuevoValor) {
        double variacion = ((nuevoValor - valorActual) / valorActual) * 100;
        this.valorActual = nuevoValor;
        System.out.printf("\n📈 [MERCADO] %s cotiza a $%.2f (Variación: %.2f%%)\n", divisa, nuevoValor, variacion);
        
        for (ObservadorDivisa panel : paneles) {
            panel.actualizarCotizacion(divisa, nuevoValor, variacion);
        }
    }
}

class GraficoTendencias implements ObservadorDivisa {
    @Override
    public void actualizarCotizacion(String divisa, double nuevoValor, double porcentajeVariacion) {
        System.out.println("  ↳ [Gráfico] Redibujando curva de tendencia para " + divisa);
    }
}

class AlarmaLimites implements ObservadorDivisa {
    @Override
    public void actualizarCotizacion(String divisa, double nuevoValor, double porcentajeVariacion) {
        if (Math.abs(porcentajeVariacion) >= 2.0) {
            System.out.println("  ↳ [Alerta Financiera] 🚨 Gran volatilidad en " + divisa);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        MercadoDivisas dolar = new MercadoDivisas("USD", 1200.0);
        dolar.agregarPanel(new GraficoTendencias());
        dolar.agregarPanel(new AlarmaLimites());

        dolar.actualizarValor(1230.0);
    }
}
