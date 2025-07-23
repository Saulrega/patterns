# Eventual Consistency Pattern

Eventual Consistency es un modelo de consistencia donde las actualizaciones a datos distribuidos se propagan gradualmente, garantizando consistencia a largo plazo pero no inmediata.

## ¿Por qué es funcional este ejemplo?

- El pedido se procesa inmediatamente y notifica al inventario.
- El inventario actualiza stock **después de 3 segundos**, simulando sincronización eventual.
- Durante ese período, el stock puede ser inconsistente entre servicios.

## Cuándo usarlo

- Cuando se necesita alta disponibilidad y escalabilidad global.
- En sistemas donde consistencia inmediata no es crítica.
- En arquitecturas de microservicios, bases NoSQL, sistemas de mensajería/eventos.

## Ventajas

- Permite escalar horizontalmente.
- Alta tolerancia a fallos de red o particiones.
- Reduce locks y bloqueos entre nodos.

## Desventajas

- No hay consistencia fuerte inmediata.
- Requiere diseñar cuidadosamente la lógica de negocio para soportar inconsistencias temporales.

## Comparación

| Modelo               | Consistencia inmediata | Alta disponibilidad | Uso típico                   |
|---------------------|---------------------|------------------|--------------------------|
| Eventual Consistency | No                    | Sí                 | Bases NoSQL, microservicios  |
| Strong Consistency    | Sí                    | No                 | Bases relacionales, bancos   |
| Causal Consistency     | Parcial               | Parcial            | Sistemas colaborativos       |
