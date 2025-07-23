# Flux Pattern

Flux es un patrón de arquitectura para manejar el flujo de datos de forma unidireccional. Popularizado por React y Redux, se basa en cuatro componentes clave: Action, Dispatcher, Store y View.

## ¿Por qué es funcional este ejemplo?

- `Action`: describe qué operación realizar.
- `Dispatcher`: distribuye las acciones a los stores registrados.
- `ContadorStore`: mantiene el estado y reacciona a las acciones.
- `ConsoleView`: muestra el valor actualizado.

## Cuándo usarlo

- En interfaces complejas donde múltiples componentes comparten estado.
- Cuando se quiere tener trazabilidad total de cómo cambia el estado.
- Para facilitar debug y mantenimiento.

## Ventajas

- Flujo de datos predecible y controlado.
- Separación clara entre lógica de negocio y UI.
- Facilita debugging (cada acción puede ser logueada).

## Desventajas

- Más boilerplate en comparación con estados locales simples.
- No tan flexible como arquitecturas basadas en eventos asincrónicos.

## Comparación

| Patrón      | Flujo de datos | Trazabilidad | Boilerplate |
|-------------|----------------|--------------|-------------|
| Flux        | Unidireccional | Alta         | Medio/Alto  |
| MVC         | Bidireccional  | Media        | Bajo        |
| Redux       | Unidireccional | Muy Alta     | Alto        |
