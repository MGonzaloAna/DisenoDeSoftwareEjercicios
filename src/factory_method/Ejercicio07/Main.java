package factory_method.Ejercicio07;

// 1. Interfaz de Producto
interface ComponenteUI {
    void renderizar();
}

// 2. Productos Concretos
class BotonDarkDesktop implements ComponenteUI {
    @Override
    public void renderizar() {
        System.out.println("  ↳ [Boton Dark Desktop] Renderizando botón con fondo #1E1E1E, borde redondeado de 4px y fuente Segoe UI.");
    }
}

class BotonMinimalMobile implements ComponenteUI {
    @Override
    public void renderizar() {
        System.out.println("  ↳ [Boton Minimal Mobile] Renderizando botón plano sin bordes, color azul primario #007AFF y soporte para gestos.");
    }
}

// 3. Creador Abstracto
abstract class UIFactory {
    public abstract ComponenteUI crearComponente();

    public void dibujarUI() {
        ComponenteUI comp = crearComponente();
        comp.renderizar();
    }
}

// 4. Creadores Concretos
class DarkDesktopUIFactory extends UIFactory {
    @Override public ComponenteUI crearComponente() { return new BotonDarkDesktop(); }
}

class MinimalMobileUIFactory extends UIFactory {
    @Override public ComponenteUI crearComponente() { return new BotonMinimalMobile(); }
}

// 5. Clase de Ejecución
public class Main {
    public static void main(String[] args) {
        System.out.println("💻 [UI ADAPTATIVA] Tema seleccionado: Escritorio Oscuro");
        UIFactory factoryDesktop = new DarkDesktopUIFactory();
        factoryDesktop.dibujarUI();

        System.out.println("[UI ADAPTATIVA] Tema seleccionado: Móvil Minimalista");
        UIFactory factoryMobile = new MinimalMobileUIFactory();
        factoryMobile.dibujarUI();
    }
}
