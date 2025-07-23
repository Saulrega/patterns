# Servant Pattern

El Servant Pattern desacopla comportamiento común en un objeto externo (“servidor”) que provee servicios a múltiples objetos que no tienen relación jerárquica directa.

## ¿Por qué es funcional este ejemplo?

- `Circle` y `Square` no contienen lógica de movimiento.
- `MovementServant` provee esa lógica y recibe los objetos a mover.
- Se evita duplicar código en cada clase.

## Cuándo usarlo

- Cuando varias clases necesitan comportamiento común, pero no es parte natural de su responsabilidad.
- Cuando se quiere mantener el principio de responsabilidad única.
- Cuando no se puede usar herencia o no se quiere acoplar la lógica en una clase base.

## Ventajas

- Reduce duplicación de lógica.
- Facilita mantenimiento y evolución del comportamiento compartido.
- Evita clases jerárquicas infladas.

## Desventajas

- Requiere que los objetos “cooperadores” tengan una interfaz mínima común.
- Puede parecer menos OO puro (delegás la lógica en un helper externo).

## Comparación

| Patrón       | Lógica externa | Compartir comportamiento | Cambia en runtime | Uso típico           |
|-------------|----------------|------------------------|-------------------|----------------------|
| Servant     | Sí             | Sí                    | Sí                | Movimiento, helpers  |
| Strategy    | Sí             | Sí                    | Sí (1 activo)     | Algoritmos intercambiables |
| Decorator   | No             | Parcial               | Sí                | Añadir comportamiento |
