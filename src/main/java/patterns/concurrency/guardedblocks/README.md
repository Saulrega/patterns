# Guarded Blocks Pattern

El Guarded Blocks Pattern coordina threads usando un **bloque sincronizado** y la condición de espera (`wait()`) para suspender un thread hasta que una **condición guardada** se vuelve verdadera.

## ¿Por qué es funcional este ejemplo?

- `put()` espera mientras la cola está llena.
- `take()` espera mientras la cola está vacía.
- Cuando la condición cambia (`queue.offer()` o `queue.poll()`), se llama a `notifyAll()` para despertar threads.

## Cuándo usarlo

- Cuando un thread necesita suspenderse hasta que otro thread **cambie el estado compartido**.
- En patrones Producer-Consumer, monitores de recursos, sistemas de paso de mensajes sincronizados.
- Cuando se necesita control fino de sincronización.

## Ventajas

- Garantiza condiciones correctas antes de proceder.
- Patrón robusto y clásico de sincronización.
- Base de estructuras de datos concurrentes en Java.

## Desventajas

- Puede ser difícil de mantener y debuggear en sistemas complejos.
- Si no se maneja correctamente `notify()/wait()`, puede haber deadlocks o starvation.

## Comparación

| Técnica               | Bloquea esperando | Despierta por condición | Seguro en concurrencia |
|---------------------|----------------|--------------------|-----------------|
| Guarded Blocks          | Sí                  | Sí                      | Sí               |
| Spinlock                   | No (busy wait)        | No                      | Parcial            |
| Balking                     | No                  | N/A                      | Parcial            |
