# Version Number Pattern (Optimistic Locking)

Este patrón se utiliza para evitar conflictos de concurrencia mediante el uso de un campo `version`. Antes de actualizar un registro, se verifica que la versión coincida con la esperada.

## ¿Por qué es funcional este ejemplo?

- Dos procesos leen el mismo producto.
- Uno lo actualiza y aumenta su versión.
- El otro intenta actualizar con la versión antigua y falla.
- Se evita la sobrescritura sin necesidad de bloqueos.

## Cuándo usarlo

- En entornos distribuidos o APIs REST donde no se mantienen transacciones activas.
- En sistemas de edición concurrente como e-commerce, CMS o ERP.
- Cuando se prefiere concurrencia optimista (sin locks).

## Ventajas

- No requiere bloqueo de registros.
- Escala bien en sistemas de alta concurrencia.
- Previene pérdida de datos silenciosa.

## Desventajas

- Requiere manejar excepciones de versión.
- En sistemas con alta contención, puede generar muchos conflictos.

## Comparación

| Estrategia             | Bloqueo | Control de cambios | Requiere manejo especial |
|------------------------|---------|--------------------|---------------------------|
| Optimistic Locking     | ❌      | ✅ (versión)       | ✅                        |
| Pessimistic Locking    | ✅      | ❌ (bloqueo duro)   | ❌                        |
| Sin control            | ❌      | ❌                 | ❌ (riesgo de pérdida)    |
