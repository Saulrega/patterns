# Future Pattern

El Future Pattern representa el resultado eventual de una operación asincrónica. Permite enviar tareas concurrentes y obtener el resultado más adelante.

## ¿Por qué es funcional este ejemplo?

- Usamos `ExecutorService` para ejecutar una tarea en segundo plano.
- `Future` encapsula el resultado pendiente.
- `get()` permite recuperar el resultado cuando está listo.

## Cuándo usarlo

- Consultas remotas asincrónicas.
- Cálculos concurrentes que retornan un valor.
- Integrar concurrencia en flujos de negocio donde se necesita el resultado más adelante.

## Ventajas

- Simple de usar con `ExecutorService`.
- Maneja sincronización interna de hilos.
- Encapsula cancelación y control de tareas (`cancel()`, `isDone()`).

## Desventajas

- `get()` es bloqueante (puede generar esperas largas si no se maneja bien).
- API básica, no soporta encadenamiento fluido como `CompletableFuture`.

## Comparación

| Técnica           | No bloqueante | Encadenamiento de pasos | Control cancelación |
|------------------|-------------|----------------------|-----------------|
| Future Pattern       | Parcial        | No                       | Sí                |
| CompletableFuture     | Sí               | Sí                         | Sí                |
| Callback crudo         | Sí               | No                       | No               |
