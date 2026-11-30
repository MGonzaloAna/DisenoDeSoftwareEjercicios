package singleton.ejercicio10;

import java.lang.reflect.Constructor;
import java.time.Instant;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        AuditTrail auditor = AuditTrail.INSTANCE;

        System.out.println("--- Misma instancia y proteccion contra duplicacion ---");
        System.out.println("Misma instancia: " + (auditor == AuditTrail.INSTANCE));
        try {
            Constructor<AuditTrail> c = AuditTrail.class.getDeclaredConstructor(String.class, int.class);
            c.setAccessible(true);
            c.newInstance("COPIA", 1);
        } catch (Exception e) {
            System.out.println("Reflexion BLOQUEADA: " + e.getClass().getSimpleName() + " -> " + e.getMessage());
        }

        System.out.println("\n--- 4 operadores registrando 25 acciones criticas cada uno, en simultaneo ---");
        String[] acciones = {"TRANSFERENCIA", "CAMBIO_PRIVILEGIO", "RETIRO", "BLOQUEO_CUENTA"};
        Thread[] operadores = new Thread[4];
        for (int o = 0; o < operadores.length; o++) {
            final int id = o + 1;
            operadores[o] = new Thread(() -> {
                for (int i = 1; i <= 25; i++) {
                    AuditTrail.INSTANCE.registrar("SES-" + id, "operador" + id,
                            acciones[i % acciones.length], "operacion " + i);
                }
            }, "Operador-" + id);
            operadores[o].start();
        }
        for (Thread t : operadores) t.join();

        System.out.println("\n--- Validacion de la traza ---");
        List<AuditEntry> traza = auditor.obtenerTraza();
        System.out.println("Total de registros: " + auditor.cantidadRegistros() + " (esperados: 100)");

        boolean secuenciaEstricta = true;
        boolean cronologico = true;
        Instant anterior = Instant.EPOCH;
        for (int i = 0; i < traza.size(); i++) {
            if (traza.get(i).secuencia() != i + 1) secuenciaEstricta = false;
            if (traza.get(i).marcaTiempo().isBefore(anterior)) cronologico = false;
            anterior = traza.get(i).marcaTiempo();
        }
        System.out.println("Secuencia 1..100 sin huecos ni repetidos: " + secuenciaEstricta);
        System.out.println("Orden cronologico no decreciente:         " + cronologico);
        System.out.println("Cadena de hashes integra:                 " + auditor.verificarIntegridad());

        System.out.println("\n--- Muestra de la traza ---");
        for (int i = 0; i < 3; i++) System.out.println(traza.get(i).resumen());
        System.out.println("...");
        System.out.println(traza.get(traza.size() - 1).resumen());

        System.out.println("\n--- La traza es inmutable ---");
        try {
            traza.remove(0);
        } catch (UnsupportedOperationException e) {
            System.out.println("Borrar un registro fue bloqueado: UnsupportedOperationException");
        }
    }
}
