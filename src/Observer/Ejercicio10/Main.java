package Observer.Ejercicio10;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

interface ObservadorRiesgo {
    String getNombre();
    void procesar(String cliente, String nivelRiesgo);
}

class CumplimientoLegal implements ObservadorRiesgo {
    public String getNombre() { return "Cumplimiento legal"; }

    public void procesar(String cliente, String nivelRiesgo) {
        System.out.println("Cumplimiento legal revisó a " + cliente
                + ": " + nivelRiesgo);
    }
}

class PrevencionLavado implements ObservadorRiesgo {
    public String getNombre() { return "Prevención de lavado"; }

    public void procesar(String cliente, String nivelRiesgo) {
        System.out.println("Prevención de lavado revisó a " + cliente
                + ": " + nivelRiesgo);
    }
}

class ReporteRegulatorio implements ObservadorRiesgo {
    public String getNombre() { return "Reporte regulatorio"; }

    public void procesar(String cliente, String nivelRiesgo) {
        throw new RuntimeException("no se pudo generar el reporte");
    }
}

final class RegistroAuditoria {
    private final String observador;
    private final String resultado;

    public RegistroAuditoria(String observador, String resultado) {
        this.observador = observador;
        this.resultado = resultado;
    }

    @Override
    public String toString() {
        return observador + ": " + resultado;
    }
}

class GestorRiesgo {
    private final List<ObservadorRiesgo> observadores =
            new CopyOnWriteArrayList<>();
    private final List<RegistroAuditoria> auditoria = new ArrayList<>();

    public void suscribir(ObservadorRiesgo observador) {
        observadores.add(observador);
    }

    public synchronized void cambiarRiesgo(String cliente, String nivelRiesgo) {
        System.out.println("Cambio de riesgo para " + cliente
                + ": " + nivelRiesgo);

        for (ObservadorRiesgo observador : observadores) {
            try {
                observador.procesar(cliente, nivelRiesgo);
                auditoria.add(new RegistroAuditoria(
                        observador.getNombre(), "NOTIFICACIÓN EXITOSA"));
            } catch (Exception e) {
                auditoria.add(new RegistroAuditoria(
                        observador.getNombre(), "INCIDENCIA: " + e.getMessage()));
            }
        }
    }

    public synchronized List<RegistroAuditoria> obtenerAuditoria() {
        return Collections.unmodifiableList(new ArrayList<>(auditoria));
    }
}

public class Main {
    public static void main(String[] args) {
        GestorRiesgo gestor = new GestorRiesgo();
        gestor.suscribir(new CumplimientoLegal());
        gestor.suscribir(new PrevencionLavado());
        gestor.suscribir(new ReporteRegulatorio());

        gestor.cambiarRiesgo("Cliente 458", "ALTO");

        System.out.println("\nRegistro de auditoría:");
        for (RegistroAuditoria registro : gestor.obtenerAuditoria()) {
            System.out.println("- " + registro);
        }
    }
}
