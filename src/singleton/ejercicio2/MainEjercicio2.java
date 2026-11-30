package singleton.ejercicio2;

public class MainEjercicio2 {
    public static void main(String[] args) {
        ConexionBD conexionModuloUsuarios = ConexionBD.getInstancia();
        conexionModuloUsuarios.ejecutarConsulta("SELECT * FROM usuarios");

        ConexionBD conexionModuloProductos = ConexionBD.getInstancia();
        conexionModuloProductos.ejecutarActualizacion("UPDATE productos SET stock = 10 WHERE id = 1");

        System.out.println("¿Ambos módulos usan la misma conexión?: " + (conexionModuloUsuarios == conexionModuloProductos));
    }
}

