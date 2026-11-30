package Observer.Ejercicio12;

import java.util.ArrayList;
import java.util.List;

enum EstadoRed { CONECTADO, DESCONECTADO, INTERMITENTE }

interface ObservadorRed {
    void actualizarEstado(EstadoRed nuevoEstado);
}

class MonitorRed {
    private EstadoRed estadoActual;
    private List<ObservadorRed> observadores = new ArrayList<>();

    public void suscribir(ObservadorRed obs) {
        observadores.add(obs);
    }

    public void desuscribir(ObservadorRed obs) {
        observadores.remove(obs);
    }

    public void cambiarEstado(EstadoRed nuevoEstado) {
        System.out.println("\n🌐 [RED] Cambio de estado detectado: " + nuevoEstado);
        this.estadoActual = nuevoEstado;
        notificar();
    }

    private void notificar() {
        for (ObservadorRed obs : observadores) {
            obs.actualizarEstado(this.estadoActual);
        }
    }
}

class IconoBarraHerramientas implements ObservadorRed {
    @Override
    public void actualizarEstado(EstadoRed nuevoEstado) {
        System.out.println("  ↳ [Icono UI] Actualizando color según estado: " + nuevoEstado);
    }
}

class TextoBarraEstado implements ObservadorRed {
    @Override
    public void actualizarEstado(EstadoRed nuevoEstado) {
        System.out.println("  ↳ [Texto UI] Mensaje: 'Conexión actual: " + nuevoEstado + "'");
    }
}

public class Main {
    public static void main(String[] args) {
        MonitorRed monitor = new MonitorRed();

        monitor.suscribir(new IconoBarraHerramientas());
        monitor.suscribir(new TextoBarraEstado());

        monitor.cambiarEstado(EstadoRed.CONECTADO);
        monitor.cambiarEstado(EstadoRed.DESCONECTADO);
    }
}
