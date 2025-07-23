# Identity Map Pattern

Este patrón mantiene un mapa de objetos únicos en memoria, asegurando que cada entidad solo se cargue una vez desde la base de datos.

## ¿Por qué es funcional este ejemplo?

- `MapaIdentidad` actúa como una cache por ID.
- `ClienteRepositorio` primero consulta en el mapa antes de cargar un cliente nuevo.
- El resultado: múltiples llamadas al mismo cliente devuelven **la misma instancia**.

## Cuándo usarlo

- Cuando necesitas evitar múltiples instancias de la misma entidad.
- Para evitar consultas innecesarias.
- En sistemas con objetos de negocio que se modifican o comparan por identidad.

## Ventajas

- Evita duplicación de objetos.
- Aumenta la eficiencia y reduce consultas.
- Mejora la consistencia en operaciones y comparaciones.

## Desventajas

- Mayor consumo de memoria.
- Requiere sincronización si se usa en entornos multihilo.
- Posibles errores si el mapa no se invalida correctamente.

## Comparación

| Enfoque            | Unicidad garantizada | Consulta rápida | Memoria controlada |
|--------------------|----------------------|------------------|---------------------|
| Identity Map       | ✅                   | ✅               | ❌                  |
| Nueva instancia    | ❌                   | ❌               | ✅                  |
| ORM con caché      | ✅                   | ✅               | ✅ (si configurable) |
