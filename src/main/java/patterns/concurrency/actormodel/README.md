# Actor Model Pattern

El Actor Model encapsula estado y comportamiento dentro de objetos (actores) que procesan mensajes de forma asíncrona y secuencial, eliminando problemas de concurrencia compartida.

## ¿Por qué es funcional este ejemplo?

- Cada actor tiene su propia cola de mensajes (`mailbox`) y thread trabajador.
- Los mensajes se procesan uno a uno, garantizando consistencia interna del actor.
- No usamos locks, ni sincronización manual.

## Cuándo usarlo

- En sistemas con alto grado de concurrencia y comunicación asíncrona.
- Cuando se quiere desacoplar componentes y evitar compartición directa de estado.
- En simulaciones, chat systems, procesamiento de eventos.

## Ventajas

- Escalable y concurrente por diseño.
- Evita bloqueos y deadlocks comunes.
- Modelo intuitivo de comunicación por mensajes.

## Desventajas

- Puede consumir muchos threads si no se optimiza.
- Debugging de flujos de mensajes puede ser complejo.

## Comparación

| Técnica             | Encapsula estado | Procesa mensajes | Concurrencia segura |
|--------------------|---------------|----------------|-----------------|
| Actor Model          | Sí                | Sí                  | Sí              |
| Active Object          | Parcial            | Parcial               | Parcial           |
| Llamada directa         | No                | No                   | No               |
