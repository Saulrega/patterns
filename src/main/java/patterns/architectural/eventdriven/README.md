# Event-Driven Architecture

En EDA, los componentes se comunican a través de eventos, lo que permite una arquitectura desacoplada, reactiva y extensible.

## ¿Por qué es funcional este ejemplo?

- `Pedido`: modelo base.
- `PedidoCreadoEvent`: representa un evento de dominio.
- `EventBus`: permite la publicación y suscripción a eventos.
- `NotificarClienteHandler` y `ActualizarStockHandler`: reaccionan de forma desacoplada al evento.

## Cuándo usarlo

- Cuando se necesita flexibilidad en el flujo de eventos.
- Para sistemas altamente desacoplados y distribuibles.
- En microservicios o sistemas de alta escalabilidad.

## Ventajas

- Bajo acoplamiento entre componentes.
- Fácil de extender (agregar listeners).
- Promueve el diseño reactivo.

## Desventajas

- Puede ser difícil de debuggear si no se documentan los flujos.
- Posible pérdida de eventos si no se persisten (en sistemas productivos).

## Comparación

| Patrón                   | Acoplamiento | Escalabilidad | Complejidad |
|--------------------------|--------------|----------------|-------------|
| Event-Driven Architecture| Muy bajo     | Alta           | Media/Alta  |
| Clean Architecture       | Bajo         | Alta           | Media       |
| MVC                      | Alto         | Baja           | Baja        |
