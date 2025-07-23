# Page Controller Pattern

El patrón Page Controller asigna un controlador específico por página o ruta, encargado de manejar la lógica de presentación y renderizado.

## ¿Por qué es funcional este ejemplo?

- `ProductoPageController` y `ClientePageController`: cada uno maneja su página.
- `App`: simula un dispatcher simple que delega por ruta.
- `Request` y `Response`: abstraen el flujo web.

## Cuándo usarlo

- En aplicaciones donde cada página tiene lógica propia.
- Cuando se quiere evitar centralizar todo en un único controller.
- En sitios web clásicos, formularios, landing pages.

## Ventajas

- Simple y directo.
- Lógica desacoplada por página.
- Ideal para sitios web tradicionales.

## Desventajas

- Duplicación de lógica común (auth, logs, etc.).
- Escalabilidad limitada para apps más dinámicas.
- Puede volverse confuso si no se organiza bien.

## Comparación

| Patrón           | Centralización | Reutilización | Escalabilidad |
|------------------|----------------|----------------|----------------|
| Page Controller  | Baja           | Baja/Media     | Media          |
| Front Controller | Alta           | Alta           | Alta           |
| MVC              | Media          | Alta           | Alta           |
