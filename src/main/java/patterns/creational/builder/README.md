# Builder Pattern

Este patrón permite construir objetos complejos paso a paso, separando la construcción de la representación.

## ¿Por qué es funcional este ejemplo?

- `MealBuilder` define los pasos para construir una comida.
- `VegMealBuilder` y `NonVegMealBuilder` implementan esos pasos con variaciones.
- `MealDirector` orquesta la construcción sin saber qué tipo exacto de comida se está armando.
- `App` muestra cómo usarlo de forma desacoplada.

## Cuándo usarlo

- Cuando el proceso de creación de un objeto debe permitir diferentes representaciones.
- Cuando se necesita más control sobre el proceso de construcción.

## Ventajas

- Separación clara entre construcción y representación.
- Facilita agregar nuevas variantes sin romper código existente.

## Desventajas

- Puede ser overkill para objetos simples.

## Comparación

| Patrón            | Flexibilidad | Separación de Concerns | Uso típico                        |
|-------------------|--------------|-------------------------|-----------------------------------|
| Builder           | Alta         | Alta                    | Objetos complejos paso a paso     |
| Factory Method    | Media        | Alta                    | Subclases específicas             |
| Abstract Factory  | Alta         | Muy alta                | Familias de objetos relacionados  |
