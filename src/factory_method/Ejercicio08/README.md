# Ejercicio 08: Refactorización a Factory Method

## Descripción
Sustituye bloques condicionales anidados de instanciación directa de compresores de archivos (ZIP, TAR, GZ) por una jerarquía de factorías polimórficas.

## Salida por Consola
```text
📦 [COMPRESIÓN] Comprimiendo archivos mediante ZipCompressorFactory...
  ↳ [Compresor ZIP] Empaquetando y comprimiendo archivos en paquete .zip con algoritmo Deflate.

📦 [COMPRESIÓN] Comprimiendo archivos mediante TarCompressorFactory...
  ↳ [Compresor TAR] Empaquetando archivos en contenedor .tar sin compresión adicional.
```
