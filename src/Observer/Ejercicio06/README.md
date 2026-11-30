# Ejercicio06 - Panel de Cotizaciones Bursátiles

## Descripción
Los paneles reciben precios y variaciones porcentuales de un activo.

## Patrón utilizado
**Observer (Observador).** Un sujeto mantiene una lista de observadores y les comunica los cambios mediante una interfaz común. De esta manera, el sujeto no necesita conocer las clases concretas que reciben las actualizaciones.

## Estructura
- `Main.java`: contiene el programa principal y las clases necesarias para este ejercicio.

## Cómo ejecutar en IntelliJ IDEA
1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir la carpeta `Ejercicio06`.
3. Abrir `Main.java`.
4. Ejecutar el método `main` con el botón verde de IntelliJ.

También se puede ejecutar desde una terminal ubicada en esta carpeta:

```bash
javac Main.java
java Main
```

## Salida de consola
```text
Nueva cotización de ACME: $105.00
Gráfico de líneas: ACME = $105.00 (variación: 5.00%)
Tabla de resumen: ACME = $105.00 (variación: 5.00%)
Alerta de volatilidad: ACME = $105.00 (variación: 5.00%)
Nueva cotización de ACME: $102.90
Gráfico de líneas: ACME = $102.90 (variación: -2.00%)
Tabla de resumen: ACME = $102.90 (variación: -2.00%)
Alerta de volatilidad: ACME = $102.90 (variación: -2.00%)
```

## Nota
El código utiliza Java estándar y no requiere dependencias externas.
