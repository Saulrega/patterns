# Decorator Pattern

El patrón Decorator permite agregar comportamiento a objetos de forma dinámica, sin modificar su código ni usar herencia directa. Se logra envolviendo el objeto original con nuevos objetos que implementan la misma interfaz.

## ¿Por qué es funcional este ejemplo?

- `Beverage` es la interfaz común.
- `Espresso` es el objeto base.
- `MilkDecorator` y `SugarDecorator` agregan comportamiento de forma dinámica.
- `App` muestra cómo componer decoradores sin alterar `Espresso`.

## Cuándo usarlo

- Cuando se quiere extender funcionalidad de forma flexible.
- Cuando se quiere evitar clases hijas para cada combinación posible.
- Cuando se necesita modificar el comportamiento de forma dinámica.

## Ventajas

- Alta flexibilidad y reutilización.
- Cumple con el principio abierto/cerrado.
- Se puede combinar libremente.

## Desventajas

- Puede generar muchas clases pequeñas.
- Debuggear la “cebolla” de decoradores puede ser difícil.

## Comparación

| Patrón     | Extiende comportamiento | Dinámico | Uso típico                     |
|------------|--------------------------|----------|--------------------------------|
| Decorator  | Sí                       | Sí       | Logs, wrappers, UI, bebidas    |
| Inheritance| Sí                       | No       | Jerarquías fijas               |
| Proxy      | Sí                       | Parcial  | Control de acceso, lazy, etc.  |
