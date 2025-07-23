# Reactor Pattern

El Reactor Pattern multiplexa múltiples fuentes de eventos usando un dispatcher central, despachando cada evento al handler correspondiente.

## ¿Por qué es funcional este ejemplo?

- Usamos `Selector` para manejar múltiples conexiones de forma no bloqueante.
- El Reactor (`run()`) espera eventos y los despacha a handlers.
- Evita necesidad de un thread por conexión, reduciendo overhead.

## Cuándo usarlo

- Servidores concurrentes de red.
- Sistemas de eventos de alto rendimiento.
- Construcción de frameworks I/O asíncronos.

## Ventajas

- Alta escalabilidad con bajo uso de threads.
- Patrón robusto y probado (usado en Netty, Node.js, libuv).
- Desacopla detección de eventos de su manejo.

## Desventajas

- Código más complejo que modelos bloqueantes.
- Requiere manejo manual de buffers y canales.

## Comparación

| Técnica            | Multiplexa conexiones | Thread por conexión | Escalable |
|------------------|----------------------|-------------------|-----------|
| Reactor Pattern     | Sí                        | No                    | Alta         |
| Thread por conexión   | No                       | Sí                    | Baja         |
| Thread Pool + Blocking | Parcial                   | Parcial                | Media       |
