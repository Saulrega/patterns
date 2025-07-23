# Fan-Out / Fan-In Pattern

Este patrón divide tareas grandes en subtareas (fan-out), que se ejecutan en paralelo, y luego reúne sus resultados (fan-in).

## ¿Por qué es funcional este ejemplo?

- Dividimos el rango [1..1000000] en 4 partes.
- Ejecutamos cada parte en un thread separado.
- Combinamos resultados parciales en la suma total.

## Cuándo usarlo

- Procesamiento paralelo de grandes datasets.
- Tareas de agregación o reducción (ej: MapReduce).
- Distribución de trabajo en pipelines de datos.

## Ventajas

- Escala horizontalmente en CPUs multi-core o clusters.
- Reduce tiempos de procesamiento.
- Patrón declarativo y robusto.

## Desventajas

- Necesita coordinación de concurrencia.
- Riesgo de saturar recursos si no se controla la cantidad de subtareas.

## Comparación

| Técnica             | Paraleliza | Combina resultados | Escalable |
|-------------------|----------|-------------------|----------|
| Fan-Out / Fan-In     | Sí          | Sí                    | Alta         |
| Procesamiento secuencial | No        | N/A                   | Baja        |
| Batch simple           | Parcial      | Parcial                 | Media       |
