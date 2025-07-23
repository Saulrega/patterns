# Guarded Suspension Pattern

Este patrón suspende un thread mientras una condición (guard) no se cumple, reanudándolo cuando otro thread cambia el estado compartido.

## ¿Por qué es funcional este ejemplo?

- `take()` solo devuelve un elemento si el buffer no está vacío, si no, espera.
- `put()` solo agrega un elemento si el buffer no está lleno, si no, espera.
- Productor y consumidor se sincronizan de forma segura y eficiente.

## Cuándo usarlo

- En buffers compartidos (Producer-Consumer).
- En sistemas donde un thread depende de un estado antes de continuar.
- En gestión de recursos limitados (ej: pool de conexiones).

## Ventajas

- Garantiza condiciones correctas antes de proceder.
- Simple de implementar con `wait()` / `notify()`.
- Patrón robusto para sincronización de threads.

## Desventajas

- Posibles deadlocks o starvation si se maneja incorrectamente.
- Solo aplicable a entornos bloqueantes (no reactivo).

## Comparación

| Técnica                 | Suspende thread | Espera condición | Requiere sincronización |
|----------------------|----------------|----------------|--------------------|
| Guarded Suspension     | Sí                  | Sí                   | Sí                  |
| Balking                     | No                 | N/A                  | Parcial               |
| Spinlock                    | No (busy wait)     | Parcial               | Sí                  |
