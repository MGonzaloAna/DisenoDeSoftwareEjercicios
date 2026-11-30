package singleton.ejercicio17;

import java.util.ArrayList;
import java.util.List;

/** Generador unico de numeros de atencion. El contador es privado: solo se avanza con emitir(). */
public final class AttentionNumberGenerator {

    private static final class Holder {
        private static final AttentionNumberGenerator INSTANCE = new AttentionNumberGenerator();
    }

    private int contador = 0;
    private final List<Ticket> historial = new ArrayList<>();

    private AttentionNumberGenerator() { }

    public static AttentionNumberGenerator getInstance() {
        return Holder.INSTANCE;
    }

    public synchronized Ticket emitir(String terminal) {
        if (terminal == null || terminal.isBlank()) throw new IllegalArgumentException("Terminal obligatoria");
        contador++;
        Ticket t = new Ticket(contador, terminal);
        historial.add(t);
        return t;
    }

    /** Consulta el ultimo numero emitido SIN incrementar el contador (0 si aun no hay). */
    public synchronized int ultimoEmitido() {
        return contador;
    }

    public synchronized List<Ticket> historial() {
        return List.copyOf(historial);
    }
}
