# Scatter-Gather Pattern

El Scatter-Gather Pattern distribuye un mensaje/tarea a múltiples componentes (scatter), recolecta las respuestas (gather), y consolida los resultados.

## ¿Por qué es funcional este ejemplo?

- Ejecuta 3 tareas (workers) en paralelo.
- Recolecta sus resultados en un solo paso.
- Reduce tiempo total de espera comparado con ejecución secuencial.

## Cuándo usarlo

- Cuando se necesita consolidar datos de múltiples fuentes.
- Para paralelizar subtareas de un proceso grande.
- En arquitecturas orientadas a microservicios, búsquedas federadas, agregadores de datos.

## Ventajas

- Reduce latencia total mediante paralelismo.
- Facilita agregación de datos distribuidos.
- Patrón simple de implementar con pools de hilos o librerías de concurrencia.

## Desventajas

- Puede ser complejo de manejar en casos con miles de subtareas.
- se necesita controlar timeouts y manejo de errores en tareas individuales.

## Comparación

| Técnica           | Procesamiento paralelo | Consolida resultados | Uso típico             |
|------------------|------------------|--------------------|-----------------------|
| Scatter-Gather     | Sí               | Sí                | Agregación de datos, consultas distribuidas |
| Competing Consumers | Sí               | No                | Procesamiento indiscriminado de tareas |
| Secuencial           | No              | Parcial            | Procesos pequeños y simples      |
