# Poison Pill Pattern

Este patrón usa un mensaje especial (Poison Pill) en la cola para notificar a los consumidores que deben detenerse.

## ¿Por qué es funcional este ejemplo?

- El productor controla la terminación del consumidor inyectando la poison pill.
- El consumidor termina su bucle al detectar la poison pill, sin interrupciones abruptas.
- Asegura procesamiento limpio de todos los mensajes previos antes de detener.

## Cuándo usarlo

- En shutdown ordenados de consumidores de colas.
- Sistemas de mensajería o pipelines de datos asíncronos.
- Pools de threads de procesamiento que deben cerrarse suavemente.

## Ventajas

- Shutdown controlado y predecible.
- Simplicidad y claridad del flujo de control.
- Evita pérdida de mensajes o interrupciones forzadas.

## Desventajas

- Necesita coordinación para garantizar que todos los consumidores reciban la pill.
- No es adecuado si la terminación debe ser inmediata (en ese caso usar interrupt).

## Comparación

| Técnica             | Shutdown ordenado | Procesa todos los mensajes previos | Necesita mensaje especial |
|-------------------|------------------|------------------------------|---------------------|
| Poison Pill Pattern     | Sí                  | Sí                            | Sí                   |
| Interrupt Pattern           | Parcial             | No                          | No                   |
| Forzar cierre threads        | No                 | No                          | No                   |
