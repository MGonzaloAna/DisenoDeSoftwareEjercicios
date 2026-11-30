package Observer.Ejercicio11;

import java.util.ArrayList;
import java.util.List;

interface EventoClicListener {
    void alHacerClic(String idBoton);
}

class Boton {
    private String id;
    private List<EventoClicListener> oyentes = new ArrayList<>();

    public Boton(String id) {
        this.id = id;
    }

    public void agregarListener(EventoClicListener listener) {
        oyentes.add(listener);
    }

    public void removerListener(EventoClicListener listener) {
        oyentes.remove(listener);
    }

    public void hacerClic() {
        System.out.println("\n[UI] 🖱️ Clic detectado en el botón: '" + id + "'");
        notificarOyentes();
    }

    private void notificarOyentes() {
        for (EventoClicListener oyente : oyentes) {
            oyente.alHacerClic(this.id);
        }
    }
}

class VentanaPrincipal implements EventoClicListener {
    @Override
    public void alHacerClic(String idBoton) {
        System.out.println("  ↳ [VentanaPrincipal] Procesando acción para: " + idBoton);
    }
}

class AuditoriaUI implements EventoClicListener {
    @Override
    public void alHacerClic(String idBoton) {
        System.out.println("  ↳ [AuditoriaUI] Registro guardado: Clic en " + idBoton);
    }
}

public class Main {
    public static void main(String[] args) {
        Boton btnGuardar = new Boton("btnGuardarDatos");

        VentanaPrincipal ventana = new VentanaPrincipal();
        AuditoriaUI auditoria = new AuditoriaUI();

        btnGuardar.agregarListener(ventana);
        btnGuardar.agregarListener(auditoria);

        btnGuardar.hacerClic();
    }
}
