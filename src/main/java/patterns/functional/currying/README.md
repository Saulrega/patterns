# Currying Pattern

El Currying transforma una función de múltiples argumentos en una serie de funciones unarias. Permite parcializar argumentos y construir funciones especializadas.

## ¿Por qué es funcional este ejemplo?

- `CurriedAdder.add()` devuelve una función que toma `a`, y devuelve otra función que toma `b`.
- Puede guardar funciones parcializadas (`add5`) y reutilizarlas.
- Currying de 3 argumentos permite crear cadenas de aplicación paso a paso.

## Cuándo usarlo

- Cuando se quiere crear funciones parcializadas.
- En builders funcionales.
- En procesamiento de datos o transformaciones de pipelines.

## Ventajas

- Alta reusabilidad y modularidad de funciones.
- Permite generar funciones "congelando" parámetros iniciales.
- Facilita composición de comportamientos.

## Desventajas

- Menos intuitivo para developers acostumbrados a estilo imperativo.
- La sintaxis en Java es más verbosa que en lenguajes puramente funcionales.

## Comparación

| Técnica       | Parcializable | Modular | Verbosidad en Java |
|-------------|-------------|-------|---------------|
| Currying       | Sí              | Alta     | Media              |
| Función normal | No            | Baja     | Baja               |
| Lambda simple   | Parcial         | Media     | Baja               |
