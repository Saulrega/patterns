# Producer-Consumer Pattern

Este patrón usa un buffer compartido entre productores (que generan datos) y consumidores (que los procesan). Permite desacoplar el ritmo de producción y consumo.

## ¿Por qué es funcional este ejemplo?

- Usamos `BlockingQueue` para sincronización automática.
- El productor espera cuando la cola está llena.
- El consumidor espera cuando la cola está vacía.

## Cuándo usarlo

- Procesamiento de datos en streaming.
- Desacoplar generación y procesamiento de mensajes.
- Evitar bloqueos activos o busy-waiting.

## Ventajas

- Desacopla completamente productor y consumidor.
- Sencillo de implementar con `BlockingQueue`.
- Thread-safe y robusto.

## Desventajas

- Buffer fijo: riesgo de llenar la memoria si los consumidores son demasiado lentos (en escenarios de alta producción).

## Comparación

| Técnica            | Bloquea productor | Bloquea consumidor | Desacopla |
|-------------------|----------------|-----------------|-----------|
| Producer-Consumer   | Sí                 | Sí                  | Sí          |
| Buffer no bloqueante | No                | No                  | Parcial      |
| Spinlock              | No                | No                  | No           |
