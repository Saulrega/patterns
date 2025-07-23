# Message Bus Pattern

Un patrón de arquitectura orientado a eventos donde los componentes se comunican a través de un bus de mensajes común.

## ¿Por qué es funcional este ejemplo?

- `BusDeMensajes`: publica eventos a los suscriptores registrados.
- `Evento`: objeto de datos que representa una acción o mensaje.
- `ServicioDeLogs` y `ServicioDeNotificaciones`: manejan eventos según tipo.

## Cuándo usarlo

- En sistemas con alta desacoplamiento entre servicios.
- Cuando se necesita un sistema reactivo sin acoplar emisores con receptores.
- Integraciones empresariales, CQRS, Event Sourcing.

## Ventajas

- Muy desacoplado.
- Escalable horizontalmente.
- Fácil de extender agregando nuevos listeners.

## Desventajas

- Difícil de debuggear en tiempo real.
- Riesgo de perder eventos si no hay persistencia o reintentos.
- Complejidad si crece mucho el número de eventos y handlers.

## Comparación

| Arquitectura     | Comunicación | Acoplamiento | Escalabilidad |
|------------------|---------------|--------------|----------------|
| Message Bus      | Asíncrona     | Muy bajo     | Alta           |
| Event-Driven     | Asíncrona     | Bajo         | Alta           |
| Microkernel      | Directa       | Media        | Media/Alta     |
