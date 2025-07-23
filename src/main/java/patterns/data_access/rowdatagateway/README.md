# Row Data Gateway Pattern

Este patrón representa cada fila de una tabla como un objeto que sabe cómo cargarse, guardarse y eliminarse. A diferencia de Active Record, **no contiene lógica de negocio**, solo lógica de acceso a datos.

## ¿Por qué es funcional este ejemplo?

- Cada `ClienteGateway` representa una fila individual.
- `guardar()` y `eliminar()` actúan sobre la fila correspondiente.
- `ClienteStore` simula el almacenamiento tipo tabla.

## Cuándo usarlo

- Cuando necesitas tratar filas individualmente.
- Cuando prefieres separar la lógica de negocio de la persistencia.
- Cuando tienes un sistema estructurado o procedimental.

## Ventajas

- Muy estructurado para operaciones por fila.
- Claridad sobre qué objeto accede a qué fila.
- Fácil de implementar en entornos con SQL explícito.

## Desventajas

- Acopla acceso a datos con la entidad (aunque no con lógica de negocio).
- No escala bien a dominios ricos o relaciones complejas.
- Puede producir código repetitivo sin una capa superior (como Repository).

## Comparación

| Patrón             | Unidad lógica | Tiene lógica de negocio | Escalabilidad |
|--------------------|---------------|---------------------------|---------------|
| Row Data Gateway   | Fila          | ❌                        | Media         |
| Active Record      | Fila          | ✅                        | Media         |
| Table Data Gateway | Tabla         | ❌                        | Media         |
| Repository         | Agregado      | ✅                        | Alta          |
