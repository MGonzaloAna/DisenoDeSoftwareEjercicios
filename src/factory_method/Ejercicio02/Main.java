package factory_method.Ejercicio02;

// 1. Interfaz de Producto
interface ConexionBD {
    void ejecutarConsultaPrueba();
}

// 2. Productos Concretos
class ConexionSQLite implements ConexionBD {
    @Override
    public void ejecutarConsultaPrueba() {
        System.out.println("  ↳ [Conexión SQLite] Probando consulta: SELECT 1 [Base de datos embebida local]");
    }
}

class ConexionPostgreSQL implements ConexionBD {
    @Override
    public void ejecutarConsultaPrueba() {
        System.out.println("  ↳ [Conexión PostgreSQL] Probando consulta: SELECT 1 [Servidor TCP/IP en puerto 5432]");
    }
}

// 3. Creador Abstracto
abstract class ConexionFactory {
    public abstract ConexionBD crearConexion();
}

// 4. Creadores Concretos
class SQLiteConexionFactory extends ConexionFactory {
    @Override
    public ConexionBD crearConexion() {
        return new ConexionSQLite();
    }
}

class PostgreSQLConexionFactory extends ConexionFactory {
    @Override
    public ConexionBD crearConexion() {
        return new ConexionPostgreSQL();
    }
}

// 5. Clase de Ejecución
public class Main {
    public static void main(String[] args) {
        System.out.println("[BD] Probando conexión a SQLite...");
        ConexionFactory factorySQLite = new SQLiteConexionFactory();
        ConexionBD bdSQLite = factorySQLite.crearConexion();
        bdSQLite.ejecutarConsultaPrueba();

        System.out.println("\n[BD] Probando conexión a PostgreSQL...");
        ConexionFactory factoryPostgres = new PostgreSQLConexionFactory();
        ConexionBD bdPostgres = factoryPostgres.crearConexion();
        bdPostgres.ejecutarConsultaPrueba();
    }
}