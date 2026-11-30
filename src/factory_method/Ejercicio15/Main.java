package factory_method.Ejercicio15;

// 1. Interfaz de Producto
interface Enemigo {
    String getNombre();
    int getSalud();
    int getDano();
    double getVelocidad();
    String getComportamientoTactico();
}

// 2. Productos Concretos
class SoldadoRaso implements Enemigo {
    @Override public String getNombre() { return "Soldado Raso"; }
    @Override public int getSalud() { return 100; }
    @Override public int getDano() { return 15; }
    @Override public double getVelocidad() { return 5.0; }
    @Override public String getComportamientoTactico() { return "Avance a pie cubriéndose en trincheras."; }
}

class DronCombate implements Enemigo {
    @Override public String getNombre() { return "Dron de Combate"; }
    @Override public int getSalud() { return 45; }
    @Override public int getDano() { return 30; }
    @Override public double getVelocidad() { return 12.5; }
    @Override public String getComportamientoTactico() { return "Sobrevuelo en patrón circular disparando ráfagas."; }
}

// 3. Creador Abstracto
abstract class EnemigoFactory {
    public abstract Enemigo crearEnemigo();

    public Enemigo aparecerEnPantalla() {
        Enemigo enemigo = crearEnemigo();
        System.out.println("  ↳ [ENEMIGO: " + enemigo.getNombre() + "] Salud: " + enemigo.getSalud() +
                " | Daño: " + enemigo.getDano() + " | Vel: " + enemigo.getVelocidad() +
                " | Táctica: " + enemigo.getComportamientoTactico());
        return enemigo;
    }
}

// 4. Creadores Concretos
class SoldadoFactory extends EnemigoFactory {
    @Override
    public Enemigo crearEnemigo() {
        return new SoldadoRaso();
    }
}

class DronFactory extends EnemigoFactory {
    @Override
    public Enemigo crearEnemigo() {
        return new DronCombate();
    }
}

// 5. Clase de Ejecución
public class Main {
    public static void main(String[] args) {
        System.out.println("⚔️ [GAME] Spawn de enemigo terrestre...");
        EnemigoFactory factorySoldado = new SoldadoFactory();
        factorySoldado.aparecerEnPantalla();

        System.out.println("[GAME] Spawn de enemigo aéreo...");
        EnemigoFactory factoryDron = new DronFactory();
        factoryDron.aparecerEnPantalla();
    }
}
