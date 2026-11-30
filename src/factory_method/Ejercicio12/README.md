# Ejercicio 12: Creador de Conexiones a Repositorios de Archivos

## Descripción
Encapsula la construcción de servicios de almacenamiento (Local y Nube) utilizando Factory Method para aislar las operaciones de persistencia.

## Salida por Consola
```text
💾 [STORAGE] Inicializando almacenamiento local...
  ↳ [Storage Local] Guardando 'foto_perfil.png' en disco local /var/data/
  ↳ [Storage Local] Recuperando 'foto_perfil.png' desde disco local.

☁️ [STORAGE] Inicializando almacenamiento en la nube...
  ↳ [Storage Nube] Guardando 'video_demo.mp4' en bucket AWS S3 /media/
  ↳ [Storage Nube] Recuperando 'video_demo.mp4' mediante URL firmada S3.
```
