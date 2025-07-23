# Event Sourcing

Event Sourcing guarda el estado del sistema como una secuencia de eventos. Cada cambio es un evento inmutable, y el estado actual se reconstruye aplicando esos eventos.

## ¿Por qué es funcional este ejemplo?

- `Carrito`: es una entidad que **reproduce** su estado a partir de eventos.
- `ProductoAgregadoEvent` y `ProductoRemovidoEvent`: representan cambios en el sistema.
- `EventStore`: guarda todos los eventos asociados a una entidad.

## Cuándo usarlo

- Cuando se necesita auditar todo lo que pasó en el sistema.
- En sistemas con lógica de negocio compleja que requiere trazabilidad.
- Donde se necesita "versionar" el estado o reproducirlo en un punto del tiempo.

## Ventajas

- Historia completa del sistema.
- Posibilidad de reconstuir cualquier estado pasado.
- Encaja perfecto con CQRS y EDA.

## Desventajas

- Curva de aprendizaje.
- Necesidad de proyectar los eventos a modelos de lectura (projections).
- Más código para hacer lo mismo que un simple CRUD.

## Comparación

| Patrón          | Auditabilidad | Escalabilidad | Complejidad | Persistencia |
|-----------------|---------------|----------------|-------------|--------------|
| Event Sourcing  | Muy Alta      | Alta           | Alta        | Basada en eventos |
| CRUD clásico    | Baja          | Media          | Baja        | Basada en estado  |
| CQRS            | Alta          | Alta           | Media/Alta  | Mixta             |
