# StampedLock Pattern

El StampedLock Pattern mejora la concurrencia de lectura/escritura ofreciendo tres modos de lock: lectura compartida, escritura exclusiva y lectura optimista.

## ¿Por qué es funcional este ejemplo?

- Lectura optimista permite acceso concurrente rápido en escenarios de lectura intensiva.
- Lectura bloqueante garantiza consistencia cuando hay conflicto.
- Escritura obtiene lock exclusivo para modificar el estado.

## Cuándo usarlo

- Escenarios read-heavy con pocos escritores.
- Mejora performance frente a `ReentrantReadWriteLock`.
- Algoritmos concurrentes de estructuras de datos in-memory.

## Ventajas

- Reducción de contención y mayor throughput en lectura.
- Transición automática de lectura optimista a lectura bloqueante cuando hay conflicto.
- API moderna y robusta en Java 8+.

## Desventajas

- Más compleja de usar correctamente.
- Lecturas optimistas deben validarse manualmente.

## Comparación

| Técnica               | Lectura optimista | Lectura compartida | Escritura exclusiva |
|---------------------|----------------|------------------|------------------|
| StampedLock             | Sí                  | Sí                     | Sí                    |
| ReadWriteLock            | No                  | Sí                     | Sí                    |
| ReentrantLock              | No                  | No                     | Sí                    |
