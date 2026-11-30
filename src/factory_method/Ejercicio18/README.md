# Ejercicio 18: Refactorización de Código Condicional

## Descripción
Elimina condicionales anidados (if/else o switch) reemplazando la instanciación directa de importadores de datos (CSV, JSON, XML) por una estructura polimórfica de Factory Method.

## Salida por Consola
```text
🔄 [REFACTOR] Procesando archivo mediante CsvImporterFactory...
  ↳ [Importador CSV] Parseando filas delimitadas por comas en 'datos.csv'

🔄 [REFACTOR] Procesando archivo mediante JsonImporterFactory...
  ↳ [Importador JSON] Parseando objeto clave-valor desde 'datos.json'
```
