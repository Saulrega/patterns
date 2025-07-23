# ReentrantLock Pattern

El ReentrantLock Pattern provee un mecanismo flexible de sincronización que permite control avanzado sobre adquisición y liberación de locks.

## ¿Por qué es funcional este ejemplo?

- Usamos `tryLock` para evitar bloqueo indefinido.
- El mismo thread puede reentrar al lock múltiples veces sin deadlock.
- Sección crítica protegida correctamente con `lock/unlock`.

## Cuándo usarlo

- Cuando se necesita `tryLock` o `lockInterruptibly`.
- Algoritmos concurrentes con control avanzado de bloqueo.
- Reemplazo de `synchronized` cuando la lógica lo requiere.

## Ventajas

- Más flexible que `synchronized`.
- Permite interrupción y timeouts al esperar el lock.
- Soporte para condiciones (condición de espera/notificación avanzada).

## Desventajas

- Requiere liberar el lock manualmente (cuidado de errores).
- Ligero overhead comparado con `synchronized`.

## Comparación

| Técnica               | tryLock | lock interruptible | Control avanzado |
|--------------------|---------|------------------|-----------------|
| ReentrantLock         | Sí         | Sí                      | Sí                 |
| synchronized               | No        | No                     | No                |
| Semaphore                 | Parcial     | Parcial                 | Parcial              |
