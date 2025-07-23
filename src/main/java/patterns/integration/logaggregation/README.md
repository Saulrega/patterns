# Microservices Log Aggregation Pattern

El patrón Log Aggregation centraliza los logs de múltiples microservicios en un único sistema de almacenamiento, facilitando la búsqueda, monitoreo y debugging en entornos distribuidos.

## ¿Por qué es funcional este ejemplo?

- Los logs de `OrderService` y `PaymentService` se envían a `LogAggregator`.
- El `LogAggregator` actúa como almacén central donde se combinan los logs.
- Permite ver en orden las operaciones distribuidas sobre el mismo `orderId`.

## Cuándo usarlo

- En producción para arquitecturas basadas en microservicios.
- Cuando se necesita trazabilidad completa de un flujo que atraviesa varios servicios.
- Cuando se implementa observabilidad y monitoreo de errores global.

## Ventajas

- Centraliza logs y simplifica análisis.
- Facilita correlación de eventos entre servicios.
- Mejora capacidad de respuesta ante incidentes.

## Desventajas

- Puede requerir infraestructura y recursos extra para recolección y almacenamiento.
- se necesita configurar correctamente políticas de retención y seguridad.

## Comparación

| Técnica         | Centraliza logs | Correlaciona flujos | Escalable          |
|----------------|---------------|----------------|------------------|
| Log Aggregation | Sí              | Sí                | Alta (con ELK, Loki) |
| Logs locales       | No              | No                | Limitado             |
| Telemetry/Tracing    | Parcial         | Sí                | Alta                 |
