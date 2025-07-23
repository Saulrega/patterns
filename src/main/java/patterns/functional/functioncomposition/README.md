# Function Composition Pattern 

La Function Composition consiste en combinar funciones pequeñas en una más grande, pasando la salida de una como entrada de la siguiente.

## ¿Por qué es funcional este ejemplo?

- Usamos `andThen` para encadenar dos funciones.
- Mostramos la diferencia entre `andThen` (f(x) -> g(f(x))) y `compose` (f(x) -> f(g(x))).
- Modularizamos funciones simples (`multiplyBy2`, `add10`) y creamos pipelines nuevos.

## Cuándo usarlo

- En procesamiento de datos y transformación de pipelines.
- Cuando se quiere mantener funciones pequeñas y combinables.
- En lógica declarativa y APIs funcionales.

## Ventajas

- Modularidad extrema.
- Código más declarativo y expresivo.
- Facilita testing unitario de componentes pequeños.

## Desventajas

- La lectura del flujo puede ser menos intuitiva para devs sin experiencia funcional.
- Puede generar stack traces más profundos si anidás muchas funciones.

## Comparación

| Técnica       | Componible | Modular | Encadenable |
|-------------|-----------|---------|------------|
| Function Composition | Sí          | Sí        | Sí             |
| Imperativo directo     | No          | Parcial    | No             |
| Chain of Responsibility | Parcial      | Parcial     | Parcial         |
