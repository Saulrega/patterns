# Shared Database Pattern

El patrón Shared Database permite que múltiples aplicaciones accedan a la misma base de datos compartida, intercambiando datos directamente mediante el esquema.

## ¿Por qué es funcional este ejemplo?

- `InventoryService` y `OrderService` usan la misma instancia de base (`SharedDatabase`).
- Pueden consultar y actualizar stock directamente.
- No hay latencia de sincronización ni eventos intermedios.

## Cuándo usarlo

- En sistemas monolíticos o acoplados donde todo comparte el mismo dominio de datos.
- Cuando se necesita consistencia transaccional estricta entre componentes.
- Cuando la performance y la inmediatez son prioridad y hay un equipo único manteniendo todo.

## Ventajas

- Latencia cero para compartir datos.
- Consistencia fuerte y simple (ACID) en un único store.
- Arquitectura simple de implementar.

## Desventajas

- Alto acoplamiento entre servicios.
- Dificulta la evolución hacia microservicios o componentes autónomos.
- Riesgos de performance y gobernanza en entornos con muchos equipos/sistemas.

## Comparación

| Técnica          | Latencia | Acoplamiento | Escalabilidad | Uso típico             |
|----------------|---------|-----------|--------------|--------------------|
| Shared DB        | Baja       | Alta          | Limitada          | Monolitos, legacy         |
| API + Eventos      | Media       | Baja           | Alta               | Microservicios modernos    |
| Event Sourcing     | Variable    | Baja           | Alta               | Sistemas distribuidos      |
