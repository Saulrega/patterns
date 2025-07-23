# Monitor Pattern

El Monitor Pattern encapsula el estado y la sincronización de acceso dentro de un objeto, usando bloqueos implícitos (synchronized) y condiciones (wait/notify).

## ¿Por qué es funcional este ejemplo?

- Serializa acceso concurrente al buffer.
- Threads esperan cuando la condición no permite continuar (buffer lleno/vacío).
- Coordina múltiples threads de forma segura.

## Cuándo usarlo

- Protección de estado mutable compartido.
- Sincronización de productor-consumidor.
- Implementación de estructuras concurrentes.

## Ventajas

- Encapsula sincronización en el objeto monitor.
- Patrón probado y soportado directamente por el lenguaje.
- Reduce errores de concurrencia (condiciones de carrera).

## Desventajas

- Bloqueo de threads (bloqueante).
- No tan eficiente en escenarios de alta concurrencia comparado con lock-free.

## Comparación

| Técnica             | Encapsula estado | Controla concurrencia | Bloqueante |
|-------------------|----------------|---------------------|------------|
| Monitor Pattern       | Sí               | Sí                        | Sí            |
| Lock externo            | No               | Sí                        | Sí             |
| Estructuras lock-free     | Parcial          | Parcial                   | No             |
