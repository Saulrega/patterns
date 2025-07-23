# Front Controller

Front Controller es un patrón donde una única clase maneja todas las peticiones entrantes. Es el corazón de muchos frameworks web.

## ¿Por qué es funcional este ejemplo?

- `FrontController`: único punto de entrada para requests.
- `Request` y `Response`: simulan el flujo HTTP.
- `UsuarioController` y `ProductoController`: lógica específica de cada "ruta".

## Cuándo usarlo

- En aplicaciones web que necesitan control centralizado.
- Para aplicar lógica transversal como logs, auth o manejo de errores.
- Cuando se busca extender con filtros o middlewares.

## Ventajas

- Punto único para aplicar seguridad, logs, etc.
- Menor duplicación de lógica repetitiva.
- Centraliza el flujo de la app.

## Desventajas

- Puede crecer demasiado si no se separan bien responsabilidades.
- Un solo punto de falla si no se gestiona correctamente.

## Comparación

| Patrón           | Punto único | Modularidad | Extensión |
|------------------|-------------|--------------|-----------|
| Front Controller | Sí          | Media        | Alta      |
| MVC              | No (directo a controller) | Alta | Media |
| Middleware Stack | Sí, en cadena | Muy Alta | Muy Alta |
