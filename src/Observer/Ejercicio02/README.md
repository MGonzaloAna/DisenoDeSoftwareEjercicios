# Ejercicio02 - Sincronizador de Interfaz para Reproductor Multimedia

## Descripción
Las vistas del reproductor reciben automáticamente los cambios de canción y estado.

## Patrón utilizado
**Observer (Observador).** Un sujeto mantiene una lista de observadores y les comunica los cambios mediante una interfaz común. De esta manera, el sujeto no necesita conocer las clases concretas que reciben las actualizaciones.

## Estructura
- `Main.java`: contiene el programa principal y las clases necesarias para este ejercicio.

## Cómo ejecutar en IntelliJ IDEA
1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir la carpeta `Ejercicio02`.
3. Abrir `Main.java`.
4. Ejecutar el método `main` con el botón verde de IntelliJ.

También se puede ejecutar desde una terminal ubicada en esta carpeta:

```bash
javac Main.java
java Main
```

## Salida de consola
```text
Barra inferior -> Persiana americana | Detenido
Ventana flotante -> Persiana americana | Detenido
Widget principal -> Persiana americana | Detenido
Barra inferior -> Persiana americana | Reproduciendo
Ventana flotante -> Persiana americana | Reproduciendo
Widget principal -> Persiana americana | Reproduciendo
Barra inferior -> Persiana americana | Pausado
Ventana flotante -> Persiana americana | Pausado
Widget principal -> Persiana americana | Pausado
```

## Nota
El código utiliza Java estándar y no requiere dependencias externas.
