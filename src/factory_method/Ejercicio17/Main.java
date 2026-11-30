package factory_method.Ejercicio17;

// 1. Interfaz de Producto
interface BotonUI {
    void renderizar();
}

// 2. Productos Concretos
class BotonDesktop implements BotonUI {
    @Override
    public void renderizar() {
        System.out.println("  ↳ [Boton Desktop] Dimensiones: 200x50px | Padding: 12px | Evento: Hover y Clic con mouse");
    }
}

class BotonMobile implements BotonUI {
    @Override
    public void renderizar() {
        System.out.println("  ↳ [Boton Mobile] Dimensiones: 320x60px | Padding: 20px | Evento: Touch Tap optimizado para pantalla táctil");
    }
}

// 3. Creador Abstracto
abstract class UIComponentFactory {
    public abstract BotonUI crearBoton();

    public void dibujarUI() {
        BotonUI btn = crearBoton();
        btn.renderizar();
    }
}

// 4. Creadores Concretos
class DesktopUIFactory extends UIComponentFactory {
    @Override
    public BotonUI crearBoton() {
        return new BotonDesktop();
    }
}

class MobileUIFactory extends UIComponentFactory {
    @Override
    public BotonUI crearBoton() {
        return new BotonMobile();
    }
}

// 5. Clase de Ejecución
public class Main {
    public static void main(String[] args) {
        System.out.println("🖥️ [UI FRAMEWORK] Renderizando entorno Desktop...");
        UIComponentFactory desktopFactory = new DesktopUIFactory();
        desktopFactory.dibujarUI();

        System.out.println("[UI FRAMEWORK] Renderizando entorno Mobile...");
        UIComponentFactory mobileFactory = new MobileUIFactory();
        mobileFactory.dibujarUI();
    }
}
