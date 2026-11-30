# Ejercicio 01: Generador Básico de Documentos de Texto

## Descripción
Demuestra la estructura elemental del patrón Factory Method para la creación de documentos editables (Texto Plano y Texto Enriquecido/RTF), delegando la instanciación en subclases especializadas.

## Salida por Consola
```text
📄 [DOCUMENTO] Abriendo documento mediante TextoPlanoDocumentoFactory...
  ↳ [Texto Plano] Abriendo archivo .txt -> Contenido en caracteres estándar ASCII/UTF-8.

📝 [DOCUMENTO] Abriendo documento mediante TextoEnriquecidoDocumentoFactory...
  ↳ [Texto Enriquecido] Abriendo archivo .rtf -> Soporte para negrita, cursiva y fuentes personalizadas.
```
