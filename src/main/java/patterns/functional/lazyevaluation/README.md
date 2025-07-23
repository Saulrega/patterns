# Lazy Evaluation Pattern 

La Lazy Evaluation permite diferir la evaluación de operaciones hasta que sus resultados son necesarios.

## ¿Por qué es funcional este ejemplo?

- `LazyValue` solo evalúa la operación costosa la primera vez que se llama a `get()`.
- `Stream` de Java 8 es naturalmente perezoso: solo genera valores cuando se consumen.
- Evita cálculos innecesarios y permite trabajar con secuencias potencialmente infinitas.

## Cuándo usarlo

- Cuando se tienen operaciones pesadas y se quiere optimizar rendimiento.
- En pipelines de datos (Streams) para procesamiento declarativo.
- En construcción de estructuras infinitas o recursivas.

## Ventajas

- Reduce uso de recursos.
- Facilita diseño declarativo de procesamiento de datos.
- Permite trabajar con colecciones infinitas.

## Desventajas

- Puede ser más difícil de depurar (la ejecución no es inmediata).
- Si no controlás el consumo, se puede terminar evaluando estructuras infinitas sin fin.

## Comparación

| Técnica         | Diferida | Cacheada | Uso común            |
|---------------|---------|---------|--------------------|
| Lazy Evaluation | Sí         | Opcional  | Streams, pipelines     |
| Thunk               | Sí         | No (a menos que combines con memoization) | Control de ejecución      |
| Evaluación eager | No         | N/A         | Lógica imperativa directa |
