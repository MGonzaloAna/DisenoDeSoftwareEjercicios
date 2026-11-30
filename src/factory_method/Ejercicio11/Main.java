package factory_method.Ejercicio11;

import java.util.List;

// 1. Interfaz de Producto
interface PerfilUsuario {
    String getRol();
    List<String> getPermisos();
}

// 2. Productos Concretos
class PerfilEstudiante implements PerfilUsuario {
    @Override
    public String getRol() {
        return "Estudiante";
    }

    @Override
    public List<String> getPermisos() {
        return List.of("Acceso a Aulas", "Consulta de Notas", "Inscripción a Materias");
    }
}

class PerfilDocente implements PerfilUsuario {
    @Override
    public String getRol() {
        return "Docente";
    }

    @Override
    public List<String> getPermisos() {
        return List.of("Carga de Notas", "Gestión de Cursos", "Asignación de Tareas");
    }
}

// 3. Creador Abstracto (Factory Method)
abstract class PerfilFactory {
    public abstract PerfilUsuario crearPerfil();

    public void registrarUsuario() {
        PerfilUsuario perfil = crearPerfil();
        System.out.println("  ↳ [Perfil " + perfil.getRol() + "] Rol: " + perfil.getRol() + " | Permisos: " + perfil.getPermisos());
    }
}

// 4. Creadores Concretos
class PerfilEstudianteFactory extends PerfilFactory {
    @Override
    public PerfilUsuario crearPerfil() {
        return new PerfilEstudiante();
    }
}

class PerfilDocenteFactory extends PerfilFactory {
    @Override
    public PerfilUsuario crearPerfil() {
        return new PerfilDocente();
    }
}

// 5. Clase de Ejecución
public class Main {
    public static void main(String[] args) {
        System.out.println("🎓 [REGISTRO] Creando perfil mediante PerfilEstudianteFactory...");
        PerfilFactory factoryEstudiante = new PerfilEstudianteFactory();
        factoryEstudiante.registrarUsuario();

        System.out.println("[REGISTRO] Creando perfil mediante PerfilDocenteFactory...");
        PerfilFactory factoryDocente = new PerfilDocenteFactory();
        factoryDocente.registrarUsuario();
    }
}
