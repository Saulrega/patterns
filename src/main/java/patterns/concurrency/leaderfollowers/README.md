# Leader-Followers Pattern

Este patrón organiza threads en un grupo donde uno actúa como líder (espera eventos) y los demás son seguidores. Cuando llega un evento, el líder promueve un seguidor a líder y procesa el evento.

## ¿Por qué es funcional este ejemplo?

- El thread líder siempre está listo para manejar nuevos eventos.
- Followers esperan su turno sin consumir recursos extra.
- Se reduce cambio de contexto comparado con modelos de thread pool puros.

## Cuándo usarlo

- Servidores de red multi-threaded de alto rendimiento.
- Sistemas de multiplexación de I/O.
- Procesamiento eficiente de grandes volúmenes de conexiones simultáneas.

## Ventajas

- Maximiza rendimiento de threads evitando contention excesivo.
- Patrón probado en servidores de redes (usado en frameworks como ACE).
- Reducción de cambio de contexto entre threads.

## Desventajas

- Más complejo de implementar correctamente.
- Potencial de starvation si no se rota bien el liderazgo.

## Comparación

| Técnica             | Distribuye carga | Siempre un thread esperando | Reduce cambio de contexto |
|-------------------|---------------|---------------------------|-------------------------|
| Leader-Followers     | Sí              | Sí                         | Sí                        |
| Thread Pool             | Sí              | No                         | No                         |
| Reactor Pattern          | Sí              | N/A                        | Alta                       |
