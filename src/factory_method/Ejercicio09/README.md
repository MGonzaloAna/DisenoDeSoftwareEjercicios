# Ejercicio 09: Conectores IoT para Telemetría

## Descripción
Diseña un sistema desacoplado que gestiona el ciclo de vida y reconexión de protocolos industriales IoT (MQTT y CoAP) con manejo robusto de excepciones.

## Salida por Consola
```text
🌐 [TELEMETRÍA IoT] Estableciendo canal mediante protocolo MQTT...
  ↳ [Conector MQTT] Conectando a broker mqtt://iot.broker.com:1883 [QoS 1] -> Conexión Exitosa.
  ↳ [Métrica MQTT] Estado operativo: ACTIVO

🌐 [TELEMETRÍA IoT] Estableciendo canal mediante protocolo CoAP...
  ↳ [Conector CoAP] Conectando a recurso coap://sensor.local:5683 [UDP Confirmed] -> Conexión Exitosa.
  ↳ [Métrica CoAP] Estado operativo: ACTIVO
```
