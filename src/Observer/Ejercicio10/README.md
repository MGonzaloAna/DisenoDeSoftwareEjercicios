# Ejercicio10 - Notificación de Riesgos y Cumplimiento Legal

## Descripción
Los observadores regulatorios se ejecutan secuencialmente y cada resultado queda auditado.

## Patrón utilizado
**Observer (Observador).** Un sujeto mantiene una lista de observadores y les comunica los cambios mediante una interfaz común. De esta manera, el sujeto no necesita conocer las clases concretas que reciben las actualizaciones.

## Estructura
- `Main.java`: contiene el programa principal y las clases necesarias para este ejercicio.

## Cómo ejecutar en IntelliJ IDEA
1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir la carpeta `Ejercicio10`.
3. Abrir `Main.java`.
4. Ejecutar el método `main` con el botón verde de IntelliJ.

También se puede ejecutar desde una terminal ubicada en esta carpeta:

```bash
javac Main.java
java Main
```

## Salida de consola
```text
Cambio de riesgo para Cliente 458: ALTO
Cumplimiento legal revisó a Cliente 458: ALTO
Prevención de lavado revisó a Cliente 458: ALTO

Registro de auditoría:
- Cumplimiento legal: NOTIFICACIÓN EXITOSA
- Prevención de lavado: NOTIFICACIÓN EXITOSA
- Reporte regulatorio: INCIDENCIA: no se pudo generar el reporte
```

## Nota
El código utiliza Java estándar y no requiere dependencias externas.
