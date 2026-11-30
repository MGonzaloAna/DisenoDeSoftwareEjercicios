package singleton.ejercicio10;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.HexFormat;

/**
 * Registro de auditoria INMUTABLE (record). Cada registro guarda el hash del anterior,
 * formando una cadena: alterar cualquier entrada rompe todos los hashes siguientes.
 */
public record AuditEntry(long secuencia, Instant marcaTiempo, String sesion, String operador,
                         String accion, String detalle, String hashAnterior, String hash) {

    static String calcularHash(long secuencia, Instant marca, String sesion, String operador,
                               String accion, String detalle, String hashAnterior) {
        String contenido = String.join("|", String.valueOf(secuencia), marca.toString(),
                sesion, operador, accion, detalle, hashAnterior);
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256")
                    .digest(contenido.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(digest);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 no disponible", e);
        }
    }

    public String resumen() {
        return String.format("#%03d | %s | %s | %s | %s | %s | hash=%s...",
                secuencia, marcaTiempo, sesion, operador, accion, detalle, hash.substring(0, 12));
    }
}
