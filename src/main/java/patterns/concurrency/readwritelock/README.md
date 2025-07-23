# Read-Write Lock Pattern

El Read-Write Lock Pattern separa la sincronización en dos modos: lectura compartida y escritura exclusiva, optimizando concurrencia en escenarios dominados por lectura.

## ¿Por qué es funcional este ejemplo?

- `readLock` permite múltiples lectores concurrentes.
- `writeLock` garantiza acceso exclusivo para la escritura.
- Evitamos bloquear completamente todas las operaciones como sucede con un lock exclusivo simple.

## Cuándo usarlo

- Sistemas de caché en memoria.
- Datos compartidos con pocas modificaciones.
- Escenarios de alta concurrencia con dominancia de lectura.

## Ventajas

- Mejora throughput en escenarios read-heavy.
- Patrón bien soportado en Java (`ReentrantReadWriteLock`).
- Fácil de implementar comparado con locks de bajo nivel.

## Desventajas

- Potencial de **starvation** de escritores si las lecturas son muy frecuentes.
- Ligera complejidad extra en comparación con locks simples.

## Comparación

| Técnica             | Lectores concurrentes | Escritura exclusiva | Evita bloqueo global |
|-------------------|--------------------|------------------|------------------|
| Read-Write Lock       | Sí                  | Sí                    | Sí                |
| ReentrantLock            | No                 | Sí                    | No                |
| Synchronized               | No                 | Sí                    | No                |
