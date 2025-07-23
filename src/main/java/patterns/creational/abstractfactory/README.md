# Abstract Factory Pattern

Este patrón permite crear familias de objetos relacionados sin especificar sus clases concretas.

## ¿Por qué es funcional este ejemplo?

- `GUIFactory` es la interfaz de fábrica abstracta.
- `MacFactory` y `WinFactory` crean productos concretos (`Boton`, `Checkbox`).
- `App` elige la fábrica según el sistema operativo y usa los productos sin conocer su implementación.

## Cuándo usarlo

- Cuando se tiene varias familias de productos relacionados.
- Cuando se quiere garantizar consistencia entre productos de una misma familia.

## Ventajas

- Bajo acoplamiento entre el cliente y las clases concretas.
- Facilidad para cambiar toda la familia de productos.

## Desventajas

- Agregar nuevas variantes de producto requiere modificar todas las fábricas.

## Comparación

| Patrón            | Flexibilidad | Separación de Concerns | Uso típico                      |
|-------------------|--------------|-------------------------|----------------------------------|
| Abstract Factory  | Alta         | Muy alta                | UIs multiplataforma, drivers     |
| Factory Method    | Media        | Alta                    | Subclases específicas            |
| Builder           | Alta         | Alta                    | Construcción paso a paso        |
