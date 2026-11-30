package singleton.ejercicio2;

public class ConexionBD {
    private static ConexionBD instancia;
    private boolean conectada;

    private ConexionBD() {
        this.conectada = true;
        System.out.println("-> [BD] Estableciendo conexión física con la Base de Datos...");
    }

    public static ConexionBD getInstancia() {
        if (instancia == null) {
            instancia = new ConexionBD();
        }
        return instancia;
    }

    public void ejecutarConsulta(String sql) {
        if (conectada) {
            System.out.println("Ejecutando consulta: " + sql + " [Usando la conexión activa]");
        }
    }

    public void ejecutarActualizacion(String sql) {
        if (conectada) {
            System.out.println("Ejecutando actualización: " + sql + " [Usando la conexión activa]");
        }
    }
}

