package factory_method.Ejercicio05;

// 1. Interfaz de Producto
interface Personaje {
    String getClase();
    int getVida();
    int getAtaque();
    int getDefensa();
    String getArmaInicial();
}

// 2. Productos Concretos
class Guerrero implements Personaje {
    @Override public String getClase() { return "Guerrero"; }
    @Override public int getVida() { return 150; }
    @Override public int getAtaque() { return 25; }
    @Override public int getDefensa() { return 30; }
    @Override public String getArmaInicial() { return "Espada de Acero de Dos Manos"; }
}

class Mago implements Personaje {
    @Override public String getClase() { return "Mago"; }
    @Override public int getVida() { return 80; }
    @Override public int getAtaque() { return 45; }
    @Override public int getDefensa() { return 10; }
    @Override public String getArmaInicial() { return "Báculo Arcano Elemental"; }
}

// 3. Creador Abstracto
abstract class PersonajeFactory {
    public abstract Personaje crearPersonaje();

    public Personaje invocarPersonaje() {
        Personaje p = crearPersonaje();
        System.out.println("  ↳ [PERSONAJE: " + p.getClase() + "] Vida: " + p.getVida() + 
                " | Ataque: " + p.getAtaque() + " | Defensa: " + p.getDefensa() + 
                " | Arma Inicial: " + p.getArmaInicial());
        return p;
    }
}

// 4. Creadores Concretos
class GuerreroFactory extends PersonajeFactory {
    @Override public Personaje crearPersonaje() { return new Guerrero(); }
}

class MagoFactory extends PersonajeFactory {
    @Override public Personaje crearPersonaje() { return new Mago(); }
}

// 5. Clase de Ejecución
public class Main {
    public static void main(String[] args) {
        System.out.println("🛡️ [RPG] Creando personaje Guerrero...");
        PersonajeFactory factoryGuerrero = new GuerreroFactory();
        factoryGuerrero.invocarPersonaje();

        System.out.println("[RPG] Creando personaje Mago...");
        PersonajeFactory factoryMago = new MagoFactory();
        factoryMago.invocarPersonaje();
    }
}
