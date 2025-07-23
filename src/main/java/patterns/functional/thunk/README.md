# Thunk Pattern

Un Thunk encapsula una operación o cálculo diferido en una función sin argumentos, permitiendo control de evaluación.

## ¿Por qué es funcional este ejemplo?

- Se encapsula un cálculo costoso en `Thunk<Integer>`.
- Solo se ejecuta cuando se llama a `evaluate()`.
- Combinar con memoization para hacer evaluación perezosa real en `LazyThunk`.

## Cuándo usarlo

- Cuando se necesita diferir operaciones costosas.
- En implementación de lazy evaluation.
- En patrones de retry, control de flujo condicional.

## Ventajas

- Control total sobre cuándo y cómo se ejecuta una operación.
- Facilita implementación de pipelines lazy.
- Patrón simple y poderoso en funcional.

## Desventajas

- Si no se combina con memoization, se reevalúa en cada llamada.
- Puede complicar depuración si se abusa de la diferición.

## Comparación

| Técnica          | Diferida | Memoizable | Control total |
|----------------|-----------|------------|-------------|
| Thunk             | Sí           | Parcial        | Sí            |
| Ejecución directa   | No          | No            | No            |
| Future/Promise     | Sí           | Sí             | Concurrencia  |
