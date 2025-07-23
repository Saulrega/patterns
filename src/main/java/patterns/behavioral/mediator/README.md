# Mediator Pattern

Este patrón centraliza la comunicación entre múltiples objetos en una sola clase llamada **Mediador**, eliminando referencias directas entre los objetos participantes.

## ¿Por qué es funcional este ejemplo?

- `MediadorChat` actúa como el punto central de comunicación.
- Los objetos `Usuario` no se comunican directamente entre sí.
- Todos los mensajes pasan por el `Mediador`, quien coordina la entrega.

## Cuándo usarlo

- Cuando necesitas reducir el acoplamiento entre muchos objetos.
- Para centralizar la lógica de interacción entre objetos.
- En GUIs, chats, formularios complejos, o sistemas de colaboración.

## Ventajas

- Reduce el acoplamiento entre objetos.
- Centraliza y simplifica la lógica de interacción.
- Facilita mantenimiento y pruebas.

## Desventajas

- El mediador puede crecer demasiado (anti-pattern: *God Object*).
- Puede ocultar la lógica de negocio si no se diseña con claridad.

## Comparación

| Enfoque                  | Bajo acoplamiento | Centralización de lógica | Escalabilidad |
|--------------------------|-------------------|---------------------------|---------------|
| Mediator Pattern         | ✅                | ✅                        | ✅ (con cuidado) |
| Comunicación directa     | ❌                | ❌                        | ❌              |
| Eventos observables      | ✅                | ❌                        | ✅              |
