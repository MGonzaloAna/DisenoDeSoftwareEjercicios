package Observer.Ejercicio17;

import java.util.ArrayList;
import java.util.List;

interface UsuarioSubscriber {
    void alPublicarVideo(String nombreCanal, String tituloVideo);
}

class CanalStreaming {
    private String nombre;
    private List<UsuarioSubscriber> suscriptores = new ArrayList<>();

    public CanalStreaming(String nombre) { this.nombre = nombre; }

    public void suscribir(UsuarioSubscriber user) { suscriptores.add(user); }
    public void desuscribir(UsuarioSubscriber user) { suscriptores.remove(user); }

    public void subirVideo(String titulo) {
        System.out.println("\n🎬 [" + nombre + "] Subió el video: '" + titulo + "'");
        for (UsuarioSubscriber user : suscriptores) {
            user.alPublicarVideo(this.nombre, titulo);
        }
    }
}

class UsuarioApp implements UsuarioSubscriber {
    private String username;
    public UsuarioApp(String username) { this.username = username; }

    @Override
    public void alPublicarVideo(String nombreCanal, String tituloVideo) {
        System.out.println("  ↳ [Push @ " + username + "] " + nombreCanal + " subió: " + tituloVideo);
    }
}

public class Main {
    public static void main(String[] args) {
        CanalStreaming canalCode = new CanalStreaming("Java Academy");
        UsuarioApp user1 = new UsuarioApp("Gonzalo");
        UsuarioApp user2 = new UsuarioApp("Lucas");

        canalCode.suscribir(user1);
        canalCode.suscribir(user2);

        canalCode.subirVideo("Patrón Observer Explicado");
    }
}
