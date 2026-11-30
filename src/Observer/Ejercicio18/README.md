# Ejercicio 18: Refactorización hacia Bus de Eventos

## Descripción
Elimina las llamadas acopladas directas desde el Inventario hacia la Facturación, sustituyéndolas por una abstracción de tipo Observer.

## Salida por Consola
```text
📦 [INVENTARIO] Stock ajustado de Gorra Hurley: 8
  ↳ [Facturación] Actualizando presupuesto comercial...
  ↳ [Estadísticas] Recalculando métricas de rotación...
```
