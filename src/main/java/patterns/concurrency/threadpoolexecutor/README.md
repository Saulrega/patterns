# Thread Pool Executor Pattern

El Thread Pool Executor Pattern gestiona un conjunto fijo de threads reutilizables para procesar tareas concurrentes, evitando costos de creación y destrucción de threads por cada tarea.

## ¿Por qué es funcional este ejemplo?

- `Executors.newFixedThreadPool(3)` crea un pool de 3 threads.
- Solo 3 tareas corren en paralelo a la vez.
- Las tareas se encolan hasta que un thread quede libre.

## Cuándo usarlo

- Procesamiento concurrente de muchas tareas pequeñas/medianas.
- Servidores de aplicaciones (HTTP, sockets).
- Jobs asincrónicos en background.

## Ventajas

- Reutiliza threads, evitando overhead de creación/destrucción.
- Controla la cantidad de threads activos, evitando saturar CPU/memoria.
- Manejo simple y robusto de tareas concurrentes.

## Desventajas

- Si la cola crece indefinidamente y los consumidores son lentos, puede agotar memoria.
- Requiere shutdown explícito para liberar recursos.

## Comparación

| Técnica           | Reutiliza threads | Controla concurrencia | Sobrecarga creación threads |
|------------------|-----------------|-------------------|------------------------|
| Thread Pool Executor | Sí                  | Sí                    | Baja                   |
| Un thread por tarea     | No                | No                    | Alta                    |
| Reactive/Reactor         | Parcial            | Sí                     | Muy baja               |
