# Master-Worker Pattern

Este patrón divide el trabajo en subtareas y lo distribuye a un pool de workers que las procesan en paralelo. Luego el master reúne los resultados.

## ¿Por qué es funcional este ejemplo?

- El Master divide el rango [1..1000000] en 4 partes.
- Los Workers suman cada parte concurrentemente.
- El Master recolecta y suma los resultados parciales.

## Cuándo usarlo

- Procesamiento de datos pesados y paralelizables.
- Algoritmos de reducción/agregación.
- Distribución de carga en batch processing.

## Ventajas

- Acelera procesamiento usando múltiples threads/nodos.
- Modelo robusto para paralelizar tareas independientes.
- Simple de escalar aumentando cantidad de workers.

## Desventajas

- Necesita dividir tareas en partes relativamente independientes.
- Puede requerir manejo de sincronización al combinar resultados.

## Comparación

| Técnica          | Divide tareas | Combina resultados | Escalable |
|----------------|------------|------------------|---------|
| Master-Worker    | Sí           | Sí                    | Sí          |
| Secuencial          | No           | No                     | No          |
| Thread Pool simple  | Parcial       | Parcial                  | Parcial      |
