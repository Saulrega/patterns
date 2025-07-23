# Memoization Pattern

La Memoization guarda los resultados de una función pura en caché para evitar recalculados, acelerando la ejecución en llamadas repetidas.

## ¿Por qué es funcional este ejemplo?

- El wrapper `memoize` mantiene un cache por clave de argumentos.
- La función `fibonacci` pesada no recalcula los mismos valores.
- Reduce drásticamente la complejidad de Fibonacci recursivo de O(2^n) a O(n).

## Cuándo usarlo

- Cuando se tienen funciones puras con cálculos pesados.
- En algoritmos recursivos (Fibonacci, combinatorias).
- En pipelines de datos donde se repiten combinaciones de inputs.

## Ventajas

- Optimiza rendimiento de funciones puras.
- Patrón simple y fácil de implementar.
- Ideal para caching de resultados determinísticos.

## Desventajas

- Requiere memoria para mantener el cache.
- No sirve para funciones con efectos secundarios o dependientes de contexto mutable.

## Comparación

| Técnica       | Almacena resultados | Reducir tiempo | Reduce uso de memoria |
|-------------|--------------|-------------|----------------|
| Memoization   | Sí               | Sí            | No                   |
| Recalcular siempre | No              | No            | Sí                    |
| Persistencia en DB  | Sí              | Sí            | Depende                |
