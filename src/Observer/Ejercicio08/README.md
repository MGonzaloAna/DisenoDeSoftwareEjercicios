# Ejercicio08 - Refactorización de Tareas hacia Observer

## Descripción
La tarea notifica cambios de estado sin depender de módulos concretos.

## Patrón utilizado
**Observer (Observador).** Un sujeto mantiene una lista de observadores y les comunica los cambios mediante una interfaz común. De esta manera, el sujeto no necesita conocer las clases concretas que reciben las actualizaciones.

## Estructura
- `Main.java`: contiene el programa principal y las clases necesarias para este ejercicio.

## Cómo ejecutar en IntelliJ IDEA
1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir la carpeta `Ejercicio08`.
3. Abrir `Main.java`.
4. Ejecutar el método `main` con el botón verde de IntelliJ.

También se puede ejecutar desde una terminal ubicada en esta carpeta:

```bash
javac Main.java
java Main
```

## Salida de consola
```text
Tarea 'Diseñar pantalla de inicio': En progreso
CORREO: la tarea 'Diseñar pantalla de inicio' cambió a En progreso
ESTADÍSTICAS: se registró el estado En progreso
Tarea 'Diseñar pantalla de inicio': Finalizada
CORREO: la tarea 'Diseñar pantalla de inicio' cambió a Finalizada
ESTADÍSTICAS: se registró el estado Finalizada
```

## Nota
El código utiliza Java estándar y no requiere dependencias externas.
