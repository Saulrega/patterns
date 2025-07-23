# Unit of Work Pattern

Este patrón coordina la escritura de objetos nuevos, modificados y eliminados en una única transacción lógica, garantizando consistencia.

## ¿Por qué es funcional este ejemplo?

- `UnitOfWork` rastrea objetos nuevos, modificados y eliminados.
- Las operaciones se ejecutan en bloque al llamar `commit()`.
- Se simula el comportamiento transaccional atómico.

## Cuándo usarlo

- Cuando necesitas que múltiples cambios se realicen juntos o no se realicen.
- Cuando trabajas con ORM o persistencia distribuida.
- En arquitecturas orientadas a dominio o con agregados complejos.

``` java
@Transactional
```
## Ventajas

- Consistencia de datos.
- Posibilidad de revertir cambios antes de confirmar.
- Desacoplamiento entre lógica de dominio y persistencia inmediata.

## Desventajas

- Mayor complejidad en el manejo de estado.
- Puede ser redundante en aplicaciones CRUD simples.

## Comparación

| Patrón        | Persistencia inmediata | Control de cambios | Transacción lógica |
|---------------|------------------------|---------------------|---------------------|
| Active Record | ✅                     | ❌                  | ❌                  |
| DAO           | ✅                     | ❌                  | ❌                  |
| Unit of Work  | ❌ (hasta commit)      | ✅                  | ✅                  |
