# Microservices Aggregator Pattern

Este patrón permite a un componente central (aggregator) combinar datos de múltiples microservicios en una sola respuesta compuesta.

## ¿Por qué es funcional este ejemplo?

- `UsuarioService` y `OrdenService`: simulan microservicios independientes.
- `AggregatorService`: obtiene datos de ambos y los ensambla en un DTO.
- `UsuarioConOrdenesDTO`: contiene la vista unificada.

## Cuándo usarlo

- Cuando tu cliente necesita datos de varios servicios al mismo tiempo.
- Para reducir el número de llamadas HTTP desde la UI.
- En APIs compuestas, backends for frontends, etc.

## Ventajas

- Oculta la complejidad de múltiples servicios al cliente.
- Reduce latencia del lado del cliente.
- Facilita el versionado de respuestas.

## Desventajas

- Agrega acoplamiento indirecto entre servicios.
- Puede volverse un *mini-monolito* si no se cuida.

## Comparación

| Patrón                  | Cliente Simplificado | Agregación Central | Escalabilidad |
|-------------------------|----------------------|---------------------|---------------|
| Aggregator              | Sí                   | Sí                  | Media         |
| API Gateway             | Sí                   | Con lógica ligera   | Alta          |
| Cliente que llama todo  | No                   | No                  | Alta          |
