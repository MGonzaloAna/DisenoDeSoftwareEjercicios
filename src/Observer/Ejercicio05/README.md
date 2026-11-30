# Ejercicio05 - Monitor de Sensores de Humo

## Descripción
Varios sistemas de respuesta escuchan sensores ubicados en distintas plantas.

## Patrón utilizado
**Observer (Observador).** Un sujeto mantiene una lista de observadores y les comunica los cambios mediante una interfaz común. De esta manera, el sujeto no necesita conocer las clases concretas que reciben las actualizaciones.

## Estructura
- `Main.java`: contiene el programa principal y las clases necesarias para este ejercicio.

## Cómo ejecutar en IntelliJ IDEA
1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir la carpeta `Ejercicio05`.
3. Abrir `Main.java`.
4. Ejecutar el método `main` con el botón verde de IntelliJ.

También se puede ejecutar desde una terminal ubicada en esta carpeta:

```bash
javac Main.java
java Main
```

## Salida de consola
```text
¡Humo detectado en Planta baja!
CENTRAL: alarma activada en Planta baja
ROCIADORES: activados en Planta baja
CONSERJERÍA: aviso de emergencia en Planta baja
¡Humo detectado en Segundo piso!
CENTRAL: alarma activada en Segundo piso
ROCIADORES: activados en Segundo piso
```

## Nota
El código utiliza Java estándar y no requiere dependencias externas.
