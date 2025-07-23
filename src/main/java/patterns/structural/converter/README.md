# Converter Pattern

El patrón Converter transforma objetos de un tipo a otro, manteniendo separados los modelos de diferentes capas del sistema (como dominio, presentación o persistencia).

## ¿Por qué es funcional este ejemplo?

- `DomainUser` representa el modelo de negocio.
- `UserDTO` representa un modelo de transferencia.
- `UserConverter` convierte entre ambos usando una interfaz genérica `Converter`.

## Cuándo usarlo

- Cuando se necesita mantener separación de capas (Clean Architecture, DDD).
- Cuando se quiere evitar acoplar directamente la lógica de negocio con DTOs.
- Cuando se necesita testear y mantener los mapeos por separado.

## Ventajas

- Bajo acoplamiento entre capas.
- Fácil de testear y mantener.
- Permite reutilizar lógica de mapeo.

## Desventajas

- Puede generar mucho código boilerplate (aunque se puede automatizar).
- Mal usado, puede introducir duplicación.

## Comparación

| Patrón     | Uso principal     | Bidireccional | Reutilizable | Uso típico                      |
|------------|-------------------|----------------|---------------|---------------------------------|
| Adapter    | Compatibilidad     | Opcional       | Media         | Adaptar API o clase externa     |
| Converter  | Transformación     | Sí (si lo haces) | Alta        | DTO ↔ Entidad, Command ↔ Model |
| Mapper     | Transformación     | Sí              | Alta          | Similar, pero más estructurado  |
