# Bloc Pattern

El patrón Bloc (Business Logic Component) separa claramente la entrada (eventos) de la salida (estados) y mantiene la lógica de negocio desacoplada de la UI.

## ¿Por qué es funcional este ejemplo?

- `ContadorEvent`: representa los eventos que el usuario puede disparar.
- `ContadorState`: encapsula el estado actual del contador.
- `ContadorBloc`: maneja la lógica de cómo cambian los estados en base a los eventos.
- `App`: simula una UI que envía eventos al BLoC.

## Cuándo usarlo

- Cuando se quiere mantener una arquitectura reactiva y escalable.
- En UIs que requieren muchos cambios de estado.
- Si se quiere testear la lógica de negocio sin tocar la UI.

## Ventajas

- Alta separación de responsabilidades.
- Lógica de negocio totalmente testeable.
- Ideal para arquitecturas basadas en eventos.

## Desventajas

- Puede parecer overkill para apps simples.
- Requiere un poco más de boilerplate.

## Comparación

| Patrón        | Separación UI-Lógica | Testeabilidad | Complejidad |
|---------------|----------------------|----------------|-------------|
| Bloc          | Muy Alta             | Muy Alta       | Media       |
| MVC           | Media                | Media          | Baja        |
| MVVM          | Alta                 | Alta           | Alta        |
