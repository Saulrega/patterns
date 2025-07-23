# Partial Application Pattern

El Partial Application permite crear funciones más específicas a partir de funciones generales, fijando algunos argumentos.

## ¿Por qué es funcional este ejemplo?

- Usamos `BiFunction` de dos argumentos y fijamos uno (`5`) para producir `Function<Integer, Integer>`.
- Extendemos el concepto a `TriFunction`, generando `BiFunction` con un argumento fijo.
- Mantenemos el resto de los argumentos "abiertos" para invocaciones posteriores.

## Cuándo usarlo

- Cuando se necesita reutilizar funciones genéricas con valores predefinidos.
- En pipelines funcionales donde parte de la configuración se conoce de antemano.
- En APIs declarativas para construcción de validadores, transformadores o builder patterns.

## Ventajas

- Modulariza y simplifica lógica compleja.
- Reduce duplicación de código.
- Patrón claro y declarativo para parcialización de lógica.

## Desventajas

- Verbosidad extra en Java comparado con lenguajes funcionales puros.
- No aplicable a funciones con efectos secundarios complejos sin cuidado extra.

## Comparación

| Técnica          | Fijar argumentos | Modular | Reusable |
|----------------|---------------|--------|--------|
| Partial Application | Sí              | Alta      | Sí       |
| Currying             | Sí              | Alta      | Sí       |
| Función normal        | No             | Baja      | Parcial   |
