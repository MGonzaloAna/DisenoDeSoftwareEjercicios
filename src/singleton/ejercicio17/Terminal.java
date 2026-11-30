package singleton.ejercicio17;

/** Terminal de recepcion: solo puede pedir numeros; no toca el contador. */
public class Terminal {
    private final String nombre;
    private final AttentionNumberGenerator generador = AttentionNumberGenerator.getInstance();

    public Terminal(String nombre) {
        this.nombre = nombre;
    }

    public Ticket solicitarNumero() {
        return generador.emitir(nombre);
    }

    public AttentionNumberGenerator getGenerador() { return generador; }
}
