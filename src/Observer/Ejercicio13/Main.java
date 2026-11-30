package Observer.Ejercicio13;

import java.util.ArrayList;
import java.util.List;

interface ObservadorPuntaje {
    void alActualizarPuntaje(int nuevoPuntaje);
}

class Jugador {
    private int puntaje = 0;
    private List<ObservadorPuntaje> observadores = new ArrayList<>();

    public void agregarObservador(ObservadorPuntaje obs) { observadores.add(obs); }
    public void quitarObservador(ObservadorPuntaje obs) { observadores.remove(obs); }

    public void sumarPuntos(int puntos) {
        this.puntaje += puntos;
        System.out.println("\n🎮 [GAME] + " + puntos + " puntos ganados. Total: " + this.puntaje);
        notificar();
    }

    private void notificar() {
        for (ObservadorPuntaje obs : observadores) {
            obs.alActualizarPuntaje(this.puntaje);
        }
    }
}

class PantallaHUD implements ObservadorPuntaje {
    @Override
    public void alActualizarPuntaje(int nuevoPuntaje) {
        System.out.println("  ↳ [HUD Screen] SCORE: " + nuevoPuntaje);
    }
}

class SistemaRecords implements ObservadorPuntaje {
    @Override
    public void alActualizarPuntaje(int nuevoPuntaje) {
        if (nuevoPuntaje >= 100) {
            System.out.println("  ↳ [HighScores] 🏆 ¡Nuevo Récord Alcanzado!");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Jugador jugador = new Jugador();
        jugador.agregarObservador(new PantallaHUD());
        jugador.agregarObservador(new SistemaRecords());

        jugador.sumarPuntos(50);
        jugador.sumarPuntos(60);
    }
}
