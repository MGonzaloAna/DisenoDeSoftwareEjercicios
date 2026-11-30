# Ejercicio03 - Registro Automático de Auditoría por Consola

## Descripción
Las modificaciones de empleados se informan a observadores de consola y archivo.

## Patrón utilizado
**Observer (Observador).** Un sujeto mantiene una lista de observadores y les comunica los cambios mediante una interfaz común. De esta manera, el sujeto no necesita conocer las clases concretas que reciben las actualizaciones.

## Estructura
- `Main.java`: contiene el programa principal y las clases necesarias para este ejercicio.

## Cómo ejecutar en IntelliJ IDEA
1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir la carpeta `Ejercicio03`.
3. Abrir `Main.java`.
4. Ejecutar el método `main` con el botón verde de IntelliJ.

También se puede ejecutar desde una terminal ubicada en esta carpeta:

```bash
javac Main.java
java Main
```

## Salida de consola
```text
CONSOLA: Empleado modificado: Ana -> Ana Gómez
ARCHIVO: evento guardado en auditoria.log
```

## Nota
El código utiliza Java estándar y no requiere dependencias externas.
