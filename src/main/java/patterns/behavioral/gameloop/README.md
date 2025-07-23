# Game Loop Pattern

El patrón Game Loop permite ejecutar continuamente una simulación o videojuego separando las fases de **actualización** y **renderizado** en un bucle principal.

## ¿Por qué es funcional este ejemplo?

- `Juego` tiene lógica de estado y métodos `actualizar()` y `renderizar()`.
- `GameLoop` ejecuta esas operaciones repetidamente con un `Thread.sleep` simulado.
- El estado del juego cambia y se muestra de forma secuencial.

## Cuándo usarlo

- En videojuegos o simuladores.
- Para mantener consistencia en la lógica de tiempo real.
- Cuando la aplicación debe reaccionar al tiempo y eventos en ciclo constante.

## Ventajas

- Control total del flujo del juego.
- Claridad en la separación entre lógica y representación.
- Fácil de escalar con submódulos (input, física, etc.).

## Desventajas

- Requiere control preciso del tiempo (tiempo delta, frames).
- Puede volverse complejo en sistemas multihilo o con mucha lógica.

## Comparación

| Enfoque         | Bucle de control | Separación lógica/render | Flujo consistente |
|------------------|-------------------|----------------------------|-------------------|
| Game Loop        | ✅                | ✅                         | ✅                |
| Eventos sueltos  | ❌                | ❌                         | ❌                |
| Timer por acción | ❌                | ❌                         | ❌                |
