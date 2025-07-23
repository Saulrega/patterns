# Half-Sync/Half-Async Pattern

Este patrón divide la arquitectura concurrente en dos capas: una asíncrona que recibe solicitudes y las encola, y una síncrona que las procesa en un pool de threads.

## ¿Por qué es funcional este ejemplo?

- La llegada de mensajes se maneja de forma asíncrona en un thread dedicado.
- Un pool de workers síncronos procesa los mensajes desde la cola.
- Escala concurrentemente, desacoplando I/O de procesamiento.

## Cuándo usarlo

- En servidores concurrentes (HTTP, sockets).
- Cuando se tiene llegada rápida de eventos y procesamiento pesado.
- En pipelines de procesamiento de datos.

## Ventajas

- Desacopla recepción de solicitudes de procesamiento.
- Simplifica sincronización en la capa de negocio (síncrona).
- Patrón probado en servidores de alto rendimiento.

## Desventajas

- Potencial de cuellos de botella si los workers son más lentos que la llegada de tareas.
- Necesita manejo de cola y dimensionamiento de thread pool.

## Comparación

| Técnica                | Asíncrona en llegada | Síncrona en procesamiento | Escalable |
|----------------------|------------------|----------------------|-----------|
| Half-Sync/Half-Async     | Sí                   | Sí                        | Sí          |
| Todo síncrono               | No                  | Sí                        | Baja       |
| Reactor Pattern             | Sí                   | No                        | Alta        |
