package Observer.Ejercicio03;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

interface ObservadorAuditoria {
    void registrar(String mensaje);
}

class AuditoriaConsola implements ObservadorAuditoria {
    @Override
    public void registrar(String mensaje) {
        System.out.println("CONSOLA: " + mensaje);
    }
}

class AuditoriaArchivo implements ObservadorAuditoria {
    @Override
    public void registrar(String mensaje) {
        try (FileWriter archivo = new FileWriter("auditoria.log", true)) {
            archivo.write(mensaje + System.lineSeparator());
            System.out.println("ARCHIVO: evento guardado en auditoria.log");
        } catch (IOException e) {
            System.out.println("No se pudo escribir el archivo: " + e.getMessage());
        }
    }
}

class Empleado {
    private final List<ObservadorAuditoria> observadores = new ArrayList<>();
    private String nombre;

    public Empleado(String nombre) {
        this.nombre = nombre;
    }

    public void suscribir(ObservadorAuditoria observador) {
        observadores.add(observador);
    }

    public void modificarNombre(String nuevoNombre) {
        String anterior = nombre;
        nombre = nuevoNombre;
        notificar("Empleado modificado: " + anterior + " -> " + nombre);
    }

    private void notificar(String mensaje) {
        for (ObservadorAuditoria observador : observadores) {
            observador.registrar(mensaje);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Empleado empleado = new Empleado("Ana");
        empleado.suscribir(new AuditoriaConsola());
        empleado.suscribir(new AuditoriaArchivo());

        empleado.modificarNombre("Ana Gómez");
    }
}
