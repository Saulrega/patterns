# Barrier Pattern

El Barrier Pattern permite coordinar múltiples threads para que **esperen en un punto común** antes de continuar juntos.

## ¿Por qué es funcional este ejemplo?

- Usamos `CyclicBarrier` para bloquear threads hasta que todos lleguen.
- El Runnable asociado a la barrera imprime un mensaje cuando se completa.
- Después de la barrera, cada thread continúa su fase de trabajo.

## Cuándo usarlo

- Algoritmos paralelos por fases.
- Simulaciones con pasos coordinados.
- Sincronización de grupos de threads cooperativos.

## Ventajas

- Simple de implementar con `CyclicBarrier`.
- Patrón robusto para coordinar fases concurrentes.
- Reutilizable en ciclos sucesivos (por eso es *cyclic*).

## Desventajas

- Si un thread falla o se queda colgado, puede bloquear a los demás.
- No sirve para escenarios donde los grupos de threads cambian dinámicamente.

## Comparación

| Técnica            | Sincroniza threads | Reutilizable en ciclos | Despierta grupo a la vez |
|------------------|------------------|--------------------|--------------------|
| Barrier Pattern      | Sí                  | Sí                      | Sí                    |
| CountDownLatch        | Sí                  | No                      | Sí                    |
| Semaphore               | Parcial              | Sí                      | No                    |
