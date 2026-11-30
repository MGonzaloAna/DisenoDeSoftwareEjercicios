# Ejercicio01 - Notificador de Cambio de Temperatura

## Descripción
Un sensor meteorológico notifica a las pantallas suscritas cada vez que cambia la temperatura.

## Patrón utilizado
**Observer (Observador).** Un sujeto mantiene una lista de observadores y les comunica los cambios mediante una interfaz común. De esta manera, el sujeto no necesita conocer las clases concretas que reciben las actualizaciones.

## Estructura
- `Main.java`: contiene el programa principal y las clases necesarias para este ejercicio.

## Cómo ejecutar en IntelliJ IDEA
1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir la carpeta `Ejercicio01`.
3. Abrir `Main.java`.
4. Ejecutar el método `main` con el botón verde de IntelliJ.

También se puede ejecutar desde una terminal ubicada en esta carpeta:

```bash
javac Main.java
java Main
```

## Salida de consola
```text
La temperatura cambió a 24.5 °C
Pantalla recepción muestra: 24.5 °C
Pantalla segundo piso muestra: 24.5 °C
Se desuscribe la pantalla del segundo piso.
La temperatura cambió a 26.0 °C
Pantalla recepción muestra: 26.0 °C
```

## Nota
El código utiliza Java estándar y no requiere dependencias externas.
