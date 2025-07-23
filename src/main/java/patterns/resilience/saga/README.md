# Saga Pattern

El Saga Pattern gestiona transacciones distribuidas dividiéndolas en una secuencia de pasos locales y acciones compensatorias, manteniendo consistencia eventual sin necesidad de locks o coordinación global.

## ¿Por qué es funcional este ejemplo?

- Si el cobro falla, se ejecutan las acciones compensatorias de stock y pedido.
- Si todo va bien, la saga termina exitosamente.
- Evita dejar el sistema en estado inconsistente.

## Cuándo usarlo

- En sistemas distribuidos y microservicios donde no se puede usar transacciones ACID globales.
- Cuando cada paso puede fallar independientemente.
- Cuando se necesita resiliencia y consistencia eventual.

## Ventajas

- Alta escalabilidad, sin locks globales.
- Mantiene consistencia a nivel de negocio.
- Adaptable a arquitecturas orientadas a eventos.

## Desventajas

- Complejidad de coordinar pasos y compensaciones.
- No es instantáneamente consistente: usa consistencia eventual.

## Comparación

| Técnica        | Consistencia fuerte | Compensación | Escalabilidad | Uso típico         |
|---------------|--------------------|-------------|-------------|------------------|
| Saga            | No                 | Sí            | Alta          | Microservicios    |
| XA Transaction    | Sí                 | No            | Baja          | Bases de datos centralizadas |
| Fallback         | Parcial           | No            | Alta          | Degradación de servicio |
