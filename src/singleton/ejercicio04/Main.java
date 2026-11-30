package singleton.ejercicio04;

public class Main {
    public static void main(String[] args) {
        System.out.println("Inicio del programa: la cache aun NO fue creada.\n");

        CacheService moduloA = CacheService.getInstance();   // aqui se inicializa
        CacheService moduloB = CacheService.getInstance();   // reutiliza la misma
        System.out.println("moduloA == moduloB -> " + (moduloA == moduloB));

        System.out.println("\n--- Guardar y consultar ---");
        System.out.println("Guardar u1 (nuevo): " + moduloA.guardar("u1", new UserProfile("u1", "Ana Lopez", "ana@mail.com")));
        System.out.println("Guardar u2 (nuevo): " + moduloA.guardar("u2", new UserProfile("u2", "Bruno Diaz", "bruno@mail.com")));
        System.out.println("Guardar u3 (nuevo): " + moduloA.guardar("u3", new UserProfile("u3", "Carla Perez", "carla@mail.com")));
        System.out.println("Existe u2? " + moduloB.existe("u2"));
        System.out.println("Obtener u1: " + moduloB.obtener("u1").map(UserProfile::toString).orElse("no encontrado"));
        System.out.println("Obtener u99: " + moduloB.obtener("u99").map(UserProfile::toString).orElse("no encontrado"));

        System.out.println("\n--- Actualizar y eliminar ---");
        System.out.println("Actualizar u2: " + moduloA.actualizar("u2", new UserProfile("u2", "Bruno Diaz (editado)", "bruno@nuevo.com")));
        System.out.println("Actualizar u99 (no existe): " + moduloA.actualizar("u99", new UserProfile("u99", "X", "x@mail.com")));
        System.out.println("Eliminar u3: " + moduloA.eliminar("u3"));
        System.out.println("Tamano actual: " + moduloA.tamano() + " -> claves " + moduloA.claves());

        System.out.println("\n--- Capacidad limitada (maximo 3) ---");
        moduloA.guardar("u4", new UserProfile("u4", "Diego Ruiz", "diego@mail.com"));
        moduloA.guardar("u5", new UserProfile("u5", "Elena Soto", "elena@mail.com"));
        System.out.println("Claves finales: " + moduloA.claves());

        System.out.println("\n--- Proteccion del estado interno ---");
        try {
            moduloA.claves().add("intruso");
        } catch (UnsupportedOperationException e) {
            System.out.println("Modificar la copia de claves fue bloqueado: UnsupportedOperationException");
        }
        try {
            moduloA.guardar(" ", null);
        } catch (IllegalArgumentException e) {
            System.out.println("Clave invalida rechazada: " + e.getMessage());
        }
    }
}
