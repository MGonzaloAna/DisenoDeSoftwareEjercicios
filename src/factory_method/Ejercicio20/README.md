# Ejercicio 20: Emisión Empresarial de Títulos de Propiedad

## Descripción
Construye un sistema notarial automatizado de grado empresarial con validaciones de jurisdicción, firmas digitales y protección ante parámetros nulos.

## Salida por Consola
```text
🏛️ [SISTEMA NOTARIAL] Emitiendo título de propiedad bajo Jurisdicción Mendoza...
  ↳ [Validación Notarial] Verificando DNI, Dominio y Matrícula para Mendoza -> OK
  ↳ [Firma Digital] Generando hash RSA-256 notarial...
  ↳ [TÍTULO OFICIAL - MENDOZA] Dominio: MAT-99481 | Titular: Gonzalo Berrocal | Hash Notarial: HASH-MDZ-77391823

🏛️ [SISTEMA NOTARIAL] Intentando emitir título con datos incompletos...
  ↳ ❌ [ERROR NOTARIAL] Rechazo de emisión: Todos los datos legales de la jurisdicción son obligatorios.
```
