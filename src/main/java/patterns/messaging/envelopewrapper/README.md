# Envelope Wrapper Pattern

El Envelope Wrapper Pattern encapsula el mensaje de negocio dentro de un sobre que contiene metadatos o información de transporte, separando claramente datos de negocio de infraestructura.

## ¿Por qué es funcional este ejemplo?

- El payload (`Order`) no sabe nada de los headers o contexto de transporte.
- El envelope lleva metadatos de enrutamiento, timestamp y prioridad.
- El manejador puede inspeccionar y usar headers sin tocar la lógica de negocio.

## Cuándo usarlo

- Cuando se trabaja con brokers de mensajes o buses de eventos.
- Cuando se necesita agregar metadatos de transporte sin acoplarlos al modelo de negocio.
- En sistemas distribuidos que requieren tracing, correlación y control de versión de mensajes.

## Ventajas

- Limpia separación de concerns.
- Facilita tracing, enrutamiento y versionado de mensajes.
- Compatible con sistemas de mensajería robustos (RabbitMQ, Kafka, etc).

## Desventajas

- Puede agregar overhead de complejidad si no se gestiona bien.
- se necesita documentar y controlar consistentemente los headers para evitar confusiones.

## Comparación

| Técnica          | Metadatos separados | Facilita tracing | Uso típico          |
|----------------|-------------------|-------------|--------------------|
| Envelope Wrapper | Sí                | Sí          | Sistemas distribuidos |
| Payload puro        | No                | No          | Llamadas directas simples |
| Mensaje JSON simple | Parcial           | Parcial        | Sistemas ligeros           |
