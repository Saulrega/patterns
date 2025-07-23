# Layered Architecture

Una de las arquitecturas más conocidas. Divide la aplicación en capas con responsabilidades bien definidas.

## ¿Por qué es funcional este ejemplo?

- `ConsolaUI`: capa de presentación.
- `ClienteService`: capa de aplicación (orquestación).
- `Cliente`: capa de dominio (modelo de negocio).
- `ClienteRepository`: capa de infraestructura (persistencia en memoria).

## Cuándo usarlo

- En sistemas tradicionales CRUD o basados en formularios.
- Cuando se quiere una separación clara y estructurada.
- Para equipos grandes que trabajan por capas.

## Ventajas

- Muy conocida y fácil de implementar.
- Separación clara de responsabilidades.
- Ideal para aplicaciones tipo enterprise.

## Desventajas

- Puede volverse rígida o burocrática si no se abstrae bien.
- A veces hay que pasar por muchas capas para hacer algo simple.
- Si no hay buenas interfaces, puede haber acoplamiento entre capas.

## Comparación

| Arquitectura         | Simplicidad | Separación | Escalabilidad |
|----------------------|-------------|------------|----------------|
| Layered              | Alta        | Media      | Media          |
| Hexagonal            | Media       | Muy Alta   | Alta           |
| Clean Architecture   | Media       | Alta       | Alta           |
| Monolito espagueti   | Baja        | Nula       | Baja           |
