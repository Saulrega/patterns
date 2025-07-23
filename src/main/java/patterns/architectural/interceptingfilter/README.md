# Intercepting Filter Pattern

Este patrón intercepta solicitudes y permite aplicar lógica común como autenticación, logging o validaciones antes de llegar al componente de negocio.

## ¿Por qué es funcional este ejemplo?

- `FilterChain`: ejecuta los filtros en orden.
- `AuthFilter`: verifica el usuario.
- `LogFilter`: registra actividad.
- `ResourceHandler`: maneja la request solo si pasa los filtros.

## Cuándo usarlo

- En aplicaciones web para aplicar lógica transversal.
- Para implementar middlewares reutilizables.
- Cuando se quiere validar o transformar la request antes del controlador.

## Ventajas

- Filtros reutilizables, independientes y ordenables.
- Separa responsabilidades sin contaminar el core.
- Fácil de testear por separado.

## Desventajas

- El flujo puede ser difícil de seguir con muchos filtros.
- Mal ordenados, pueden generar bugs difíciles de rastrear.

## Comparación

| Patrón               | Reutilización | Control de flujo | Complejidad |
|----------------------|----------------|------------------|-------------|
| Intercepting Filter  | Alta           | Alta             | Media       |
| Front Controller     | Media          | Media            | Baja        |
| Middleware Stack     | Alta           | Muy Alta         | Media/Alta  |
