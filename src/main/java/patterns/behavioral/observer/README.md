# Observer Pattern

Este patrón define una relación de dependencia entre un objeto "sujeto" y muchos "observadores", de forma que todos los observadores son notificados automáticamente cuando el sujeto cambia su estado.

## ¿Por qué es funcional este ejemplo?

- `EstacionClima` mantiene una lista de observadores y los notifica ante cualquier cambio de temperatura.
- `PantallaTemperatura` implementa el método `actualizar` y reacciona automáticamente.

## Cuándo usarlo

- Interfaces gráficas que reaccionan a cambios.
- Sistemas de suscripción/publicación.
- Arquitecturas reactivas o basada en eventos.

## Ventajas

- Desacopla el sujeto de sus observadores.
- Soporta múltiples receptores.
- Facilita extensibilidad y reutilización.

## Desventajas

- Puede ser difícil de depurar cuando hay muchos observadores.
- El orden de notificación puede no ser controlado.

## Comparación

| Enfoque             | Desacoplamiento | Múltiples receptores | Control de flujo |
|---------------------|------------------|------------------------|------------------|
| Observer Pattern    | ✅               | ✅                     | Medio            |
| Callback directo    | ❌               | ❌                     | Alto             |
| EventBus (lib externa) | ✅            | ✅                     | ✅               |
