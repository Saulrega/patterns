# Repository Pattern

Este patrón actúa como una colección en memoria para acceder a entidades de dominio. Oculta los detalles técnicos del acceso a datos.

## ¿Por qué es funcional este ejemplo?

- La clase `Cliente` no depende de ninguna base de datos.
- `ClienteRepository` define operaciones comunes (`guardar`, `eliminar`, etc.).
- `InMemoryClienteRepository` implementa esa interfaz usando un `HashMap`, ideal para tests.

## Cuándo usarlo

- Cuando deseas aislar la lógica de negocio de la persistencia.
- Cuando implementas DDD (Domain-Driven Design).
- Cuando necesitas intercambiar fácilmente el backend (ej: memoria ↔ SQL).

## Ventajas

- Desacoplamiento limpio.
- Fácil de testear.
- Favorece buenas prácticas arquitectónicas.

## Alternativas

- DAO Pattern: similar, pero orientado más al acceso de bajo nivel.
- Active Record: útil en frameworks, pero acopla dominio y persistencia.
