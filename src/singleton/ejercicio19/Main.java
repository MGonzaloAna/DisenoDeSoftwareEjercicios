package singleton.ejercicio19;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;

public class Main {
    public static void main(String[] args) throws Exception {
        final int HILOS = 10, DOCS_POR_HILO = 3;
        Sector[] sectores = Sector.values();
        Set<Object> instancias = ConcurrentHashMap.newKeySet();
        CountDownLatch inicio = new CountDownLatch(1);

        System.out.println("##### Fase 1: " + HILOS + " hilos envian " + DOCS_POR_HILO + " documentos cada uno #####");
        Thread[] emisores = new Thread[HILOS];
        for (int h = 0; h < HILOS; h++) {
            final int hilo = h + 1;
            emisores[h] = new Thread(() -> {
                esperar(inicio);
                PrintManager gestor = PrintManager.getInstance();
                instancias.add(gestor);
                for (int d = 1; d <= DOCS_POR_HILO; d++) {
                    gestor.encolar("doc_h" + hilo + "_" + d, sectores[hilo % sectores.length], 1 + (hilo * 3 + d) % 8);
                }
            }, "Emisor-" + hilo);
            emisores[h].start();
        }
        inicio.countDown();
        for (Thread t : emisores) t.join();

        PrintManager gestor = PrintManager.getInstance();
        System.out.println("Instancias distintas vistas por los hilos: " + instancias.size());
        System.out.println("Documentos encolados: " + gestor.pendientes() + " (esperados: 30)");

        System.out.println("\n##### Fase 2: 3 operadores procesan la cola a la vez #####");
        Thread[] operadores = new Thread[3];
        for (int o = 0; o < operadores.length; o++) {
            operadores[o] = new Thread(() -> {
                while (PrintManager.getInstance().procesarSiguiente().isPresent()) { /* sigue hasta vaciar */ }
            }, "Operador-" + (o + 1));
            operadores[o].start();
        }
        for (Thread t : operadores) t.join();

        System.out.println("\n##### Verificacion #####");
        List<PrintDocument> procesados = gestor.procesados();
        Set<String> ids = new HashSet<>();
        boolean enOrden = true;
        for (int i = 0; i < procesados.size(); i++) {
            ids.add(procesados.get(i).id());
            if (!procesados.get(i).id().equals(String.format("DOC-%03d", i + 1))) enOrden = false;
        }
        System.out.println("Procesados: " + procesados.size() + " | ids distintos: " + ids.size()
                + " (cada documento exactamente una vez)");
        System.out.println("Procesados en el orden en que se encolaron: " + enOrden);
        System.out.println("Pendientes: " + gestor.pendientes());

        System.out.println();
        System.out.println(gestor.informe());
    }

    private static void esperar(CountDownLatch latch) {
        try {
            latch.await();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
