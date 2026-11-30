# Ejercicio 14: Fábrica de Generadores de Facturas Comerciales

## Descripción
Combina la validación monetaria previa con la instanciación de generadores de comprobantes fiscales (Factura PDF y Ticket Simplificado).

## Salida por Consola
```text
📄 [VENTAS] Generando comprobante en formato PDF...
  ↳ [Validación] Subtotal: $1000.00 | IVA (21%): $210.00 | Total: $1210.00 -> OK
  ↳ [FACTURA PDF] Generando documento PDF para cliente final. Subtotal: $1000.0 | IVA: $210.0 | Total: $1210.0

🧾 [VENTAS] Generando comprobante en formato Ticket...
  ↳ [Validación] Subtotal: $500.00 | IVA (21%): $105.00 | Total: $605.00 -> OK
  ↳ [TICKET CAJA] Imprimiendo ticket térmico 80mm. Total abonado: $605.0
```
