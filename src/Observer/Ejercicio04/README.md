# Ejercicio04 - Sistema de Alertas de Stock Bajo

## Descripción
Los departamentos reciben avisos cuando el stock cruza el umbral mínimo.

## Patrón utilizado
**Observer (Observador).** Un sujeto mantiene una lista de observadores y les comunica los cambios mediante una interfaz común. De esta manera, el sujeto no necesita conocer las clases concretas que reciben las actualizaciones.

## Estructura
- `Main.java`: contiene el programa principal y las clases necesarias para este ejercicio.

## Cómo ejecutar en IntelliJ IDEA
1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir la carpeta `Ejercicio04`.
3. Abrir `Main.java`.
4. Ejecutar el método `main` con el botón verde de IntelliJ.

También se puede ejecutar desde una terminal ubicada en esta carpeta:

```bash
javac Main.java
java Main
```

## Salida de consola
```text
Venta realizada. Stock de Auriculares: 8
Venta realizada. Stock de Auriculares: 3
COMPRAS: solicitar reposición de Auriculares. Stock actual: 3
MARKETING: preparar campaña para Auriculares
```

## Nota
El código utiliza Java estándar y no requiere dependencias externas.
