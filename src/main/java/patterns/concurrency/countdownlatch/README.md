# CountDownLatch Pattern

El CountDownLatch Pattern permite que un grupo de threads esperen hasta que **un conjunto de eventos** se completen.

## ¿Por qué es funcional este ejemplo?

- Inicializamos el latch con el número de workers.
- Cada worker llama `countDown()` cuando termina.
- El hilo principal espera en `await()` hasta que el latch llegue a cero.

## Cuándo usarlo

- Coordinación de inicio de fases en algoritmos concurrentes.
- Consolidar resultados de múltiples tareas en el hilo principal.
- Sincronizar pasos de setup en tests concurrentes.

## Ventajas

- API simple y directa.
- Evita necesidad de gestionar locks manuales.
- Patrón robusto y fácil de entender.

## Desventajas

- No se puede reiniciar (un latch es de un solo uso). Para sincronización cíclica usar `CyclicBarrier` o `Phaser`.

## Comparación

| Técnica              | Reutilizable | Sincroniza grupo | Bloquea hasta condición |
|--------------------|------------|------------------|--------------------|
| CountDownLatch         | No            | Sí                    | Sí                    |
| CyclicBarrier              | Sí             | Sí                    | Sí                    |
| Semaphore                  | Sí             | Parcial                | No (puede usar permits) |
