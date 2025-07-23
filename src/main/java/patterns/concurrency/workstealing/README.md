# Work Stealing Pattern

El Work Stealing Pattern distribuye tareas en colas locales por thread. Los workers inactivos roban tareas de otros para mantener la carga balanceada.

## ¿Por qué es funcional este ejemplo?

- Usamos `ForkJoinPool`, que implementa work stealing internamente.
- Cada `SumTask` subdivide el trabajo en subtareas recursivas.
- El pool distribuye y balancea dinámicamente las subtareas entre threads.

## Cuándo usarlo

- Algoritmos divide-y-vencerás (quicksort, mergesort paralelos).
- Procesamiento de árboles, grafos, o estructuras recursivas.
- Grandes cargas de trabajo fragmentadas en muchas tareas pequeñas.

## Ventajas

- Alta utilización de CPU, balance de carga dinámico.
- Escalable en hardware multi-core.
- Reducido overhead de sincronización global.

## Desventajas

- Mejor rendimiento cuando las tareas son relativamente homogéneas en tamaño.
- Algoritmos complejos pueden requerir tuning de thresholds para óptimo rendimiento.

## Comparación

| Técnica            | Balance dinámico | Sobrecarga coordinación | Escalabilidad |
|------------------|----------------|---------------------|------------|
| Work Stealing        | Sí                  | Baja                        | Alta           |
| Thread Pool simple       | No                 | Media                       | Media         |
| Reactor Pattern           | Parcial             | Baja                         | Alta           |
