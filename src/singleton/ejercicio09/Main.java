package singleton.ejercicio09;

public class Main {
    public static void main(String[] args) throws Exception {
        MetricsCollector metricas = MetricsCollector.getInstance();

        System.out.println("##### Fase 1: 4 hilos x 20000 operaciones, sin perder datos #####");
        Thread[] hilos = new Thread[4];
        for (int t = 0; t < hilos.length; t++) {
            hilos[t] = new Thread(() -> {
                MetricsCollector m = MetricsCollector.getInstance();
                for (int i = 1; i <= 20_000; i++) {
                    m.incrementarContador("http.requests");
                    if (i % 1000 == 0) m.incrementarContador("http.errors");
                    if (i % 100 == 0)  m.registrarLatencia("db.query", (i % 7) + 1);
                }
            }, "Interceptor-" + (t + 1));
            hilos[t].start();
        }
        for (Thread h : hilos) h.join();

        System.out.println(metricas.exportar());
        System.out.println("(esperado: http.requests=80000, http.errors=80, db.query n=800)");

        System.out.println("\n##### Fase 2: control de capacidad (max 3 metricas, limpieza cada 5 operaciones) #####");
        metricas.reiniciar();
        metricas.configurar(3, 5);

        metricas.incrementarContador("login");
        metricas.incrementarContador("login");
        metricas.incrementarContador("logout");
        metricas.registrarLatencia("auth", 20);
        metricas.incrementarContador("login");     // 5ta operacion -> limpieza automatica

        System.out.println("Archivado por la limpieza:");
        metricas.getArchivados().forEach(System.out::println);

        metricas.incrementarContador("a");
        metricas.incrementarContador("b");
        metricas.incrementarContador("c");
        metricas.incrementarContador("d");         // 4ta metrica distinta -> descartada

        System.out.println("\nVentana actual:");
        System.out.println(metricas.exportar());
    }
}
