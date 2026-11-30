# Ejercicio07 - Sistema de Suscripción a Canales de Noticias

## Descripción
Los usuarios reciben únicamente noticias de las categorías a las que están suscritos.

## Patrón utilizado
**Observer (Observador).** Un sujeto mantiene una lista de observadores y les comunica los cambios mediante una interfaz común. De esta manera, el sujeto no necesita conocer las clases concretas que reciben las actualizaciones.

## Estructura
- `Main.java`: contiene el programa principal y las clases necesarias para este ejercicio.

## Cómo ejecutar en IntelliJ IDEA
1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir la carpeta `Ejercicio07`.
3. Abrir `Main.java`.
4. Ejecutar el método `main` con el botón verde de IntelliJ.

También se puede ejecutar desde una terminal ubicada en esta carpeta:

```bash
javac Main.java
java Main
```

## Salida de consola
```text
Nueva noticia: Nuevos avances en inteligencia artificial
Ana recibió: Nuevos avances en inteligencia artificial [TECNOLOGIA]
Lucía recibió: Nuevos avances en inteligencia artificial [TECNOLOGIA]
Nueva noticia: El mercado cerró en alza
Ana recibió: El mercado cerró en alza [ECONOMIA]
```

## Nota
El código utiliza Java estándar y no requiere dependencias externas.
