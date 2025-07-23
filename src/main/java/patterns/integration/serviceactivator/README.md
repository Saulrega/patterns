# Service Activator Pattern

El patrón Service Activator conecta canales de mensajería con lógica de negocio. Escucha mensajes de una cola/bus y activa un servicio local para procesarlos.

## ¿Por qué es funcional este ejemplo?

- `MessageQueue` simula una cola de mensajes.
- `OrderServiceActivator` escucha y despacha pedidos a `OrderService`.
- La lógica de negocio (`OrderService`) permanece limpia y desacoplada del mecanismo de mensajería.

## Cuándo usarlo

- Cuando se procesan mensajes/eventos asíncronos de un bus/cola.
- En sistemas orientados a eventos, CQRS, procesamiento de comandos.
- Cuando se necesita desacoplar infraestructura de mensajería de la lógica de negocio.

## Ventajas

- Bajo acoplamiento entre capas de mensajería y lógica de aplicación.
- Facilita pruebas unitarias de la lógica de negocio.
- Patrón simple y ampliamente soportado por frameworks de integración.

## Desventajas

- Introduce potencial latencia (procesamiento batch/asíncrono).
- Requiere coordinación extra para manejo de fallos/reintentos en producción.

## Comparación

| Técnica           | Procesa mensajes | Desacopla lógica | Uso típico           |
|------------------|---------------|--------------|---------------------|
| Service Activator   | Sí               | Sí               | Event-driven, colas   |
| Direct Calls           | No              | No               | Apps sin mensajería     |
| Gateway                 | Parcial         | Parcial             | Acceso a sistemas externos |
