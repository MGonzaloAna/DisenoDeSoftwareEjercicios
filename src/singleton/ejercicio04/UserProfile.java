package singleton.ejercicio04;

/** Perfil de usuario inmutable: nadie puede alterarlo despues de guardarlo en cache. */
public record UserProfile(String id, String nombre, String email) { }
