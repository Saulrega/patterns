# Publish-Subscribe Pattern

El patrón Publish-Subscribe permite que los productores de mensajes (publishers) envíen eventos a un canal, mientras múltiples consumidores (subscribers) reciben solo los eventos que les interesan.

## ¿Por qué es funcional este ejemplo?

- El publisher envía mensajes al EventBus sin conocer a los suscriptores.
- Los suscriptores reaccionan solo a los mensajes relevantes.
- Fácil de agregar nuevos listeners sin modificar la lógica del publisher.

## Cuándo usarlo

- Cuando se necesita notificar a múltiples componentes de un mismo evento.
- En sistemas event-driven y arquitecturas de microservicios.
- En motores de juego y aplicaciones UI para propagar eventos de usuario.

## Ventajas

- Desacopla completamente productores y consumidores.
- Escalable y extensible: se puede agregar subscribers en tiempo de ejecución.
- Simplifica el flujo de eventos en sistemas complejos.

## Desventajas

- Los publishers no saben quién procesó sus mensajes (puede dificultar debugging).
- Si la cadena de subscribers crece, puede impactar la performance.

## Comparación

| Técnica         | Multicast | Desacopla emisor-receptor | Uso típico                  |
|---------------|-----------|----------------------|---------------------------|
| Pub/Sub          | Sí          | Sí                   | Sistemas event-driven         |
| Direct Calls      | No          | No                    | Componentes pequeños           |
| Message Broker      | Sí         | Sí                    | Sistemas distribuidos a gran escala |
