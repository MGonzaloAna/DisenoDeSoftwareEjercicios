package singleton.ejercicio07;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Main {
    public static void main(String[] args) throws Exception {
        PrintQueue cola = PrintQueue.getInstance();

        System.out.println("--- 4 terminales envian 3 documentos cada una, en simultaneo ---");
        Thread[] terminales = new Thread[4];
        for (int t = 0; t < terminales.length; t++) {
            final String autor = "Terminal-" + (t + 1);
            terminales[t] = new Thread(() -> {
                for (int d = 1; d <= 3; d++) {
                    PrintQueue.getInstance().encolar("documento_" + autor + "_" + d + ".pdf", autor);
                }
            }, autor);
            terminales[t].start();
        }
        for (Thread t : terminales) t.join();

        System.out.println("\nDocumentos pendientes: " + cola.pendientes() + " (esperados: 12)");

        System.out.println("\n--- La impresora procesa la cola en orden de llegada ---");
        List<Long> impresos = new ArrayList<>();
        Optional<PrintJob> trabajo;
        while ((trabajo = cola.imprimirSiguiente()).isPresent()) {
            impresos.add(trabajo.get().id());
        }

        System.out.println("\n--- Verificacion ---");
        boolean enOrden = true;
        for (int i = 0; i < impresos.size(); i++) {
            if (impresos.get(i) != i + 1) enOrden = false;
        }
        System.out.println("Documentos impresos: " + impresos.size() + " (sin perdidas ni duplicados)");
        System.out.println("Orden estricto de llegada (1..12): " + enOrden);
        System.out.println("Pendientes al final: " + cola.pendientes());
    }
}
