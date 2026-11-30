package singleton.ejercicio17;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Terminal[] terminales = { new Terminal("Terminal-1"), new Terminal("Terminal-2"), new Terminal("Terminal-3") };
        AttentionNumberGenerator generador = AttentionNumberGenerator.getInstance();

        System.out.println("Las 3 terminales usan el mismo generador: "
                + (terminales[0].getGenerador() == terminales[1].getGenerador()
                && terminales[1].getGenerador() == terminales[2].getGenerador()));
        System.out.println("Ultimo numero emitido al inicio: " + generador.ultimoEmitido());

        System.out.println("\n--- 21 solicitudes alternadas entre las terminales ---");
        Set<Integer> numeros = new HashSet<>();
        boolean repetidos = false;
        for (int i = 0; i < 21; i++) {
            Terminal t = terminales[i % 3];
            Ticket ticket = t.solicitarNumero();
            if (!numeros.add(ticket.numero())) repetidos = true;
            System.out.printf("%-10s -> numero %d%n", ticket.terminal(), ticket.numero());
        }

        System.out.println("\n--- Consulta sin incrementar ---");
        System.out.println("Ultimo emitido (1.a consulta): " + generador.ultimoEmitido());
        System.out.println("Ultimo emitido (2.a consulta): " + generador.ultimoEmitido());

        System.out.println("\n--- Historial ---");
        List<Ticket> historial = generador.historial();
        StringBuilder sb = new StringBuilder();
        for (Ticket t : historial) {
            sb.append(t.numero()).append(":T").append(t.terminal().charAt(t.terminal().length() - 1)).append(' ');
        }
        System.out.println(sb.toString().trim());
        boolean consecutivos = true;
        for (int i = 0; i < historial.size(); i++) {
            if (historial.get(i).numero() != i + 1) consecutivos = false;
        }
        System.out.println("Numeros entregados: " + historial.size());
        System.out.println("Hay numeros repetidos? " + repetidos);
        System.out.println("Son consecutivos desde 1? " + consecutivos);
    }
}
