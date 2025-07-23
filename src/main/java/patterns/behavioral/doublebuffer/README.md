# Double Buffer Pattern

Este patrón se utiliza para **dibujar contenido visual sin interrupciones ni parpadeos**, separando el trabajo de renderizado del que se muestra al usuario.

## ¿Por qué es funcional este ejemplo?

- Se simulan dos buffers: `Frontal` (visible) y `Trasero` (fuera de pantalla).
- El dibujo ocurre en el buffer trasero y luego se intercambian.
- El usuario nunca ve el proceso intermedio de renderizado.

## Cuándo usarlo

- En videojuegos o animaciones donde cada cuadro debe ser limpio.
- Interfaces gráficas que requieren rendimiento y suavidad.
- Motores de renderizado, simulaciones gráficas.

## Ventajas

- Evita parpadeos y artefactos visuales.
- Aumenta la calidad visual.
- Se puede usar para preparar cuadros antes de mostrarlos.

## Desventajas

- Requiere más memoria (dos buffers).
- Puede ser complejo en sistemas con múltiples capas.

## Comparación

| Enfoque              | Previene parpadeo | Memoria extra | Suavidad visual |
|----------------------|-------------------|----------------|-----------------|
| Double Buffer        | ✅                | ✅             | ✅              |
| Buffer único         | ❌                | ❌             | ❌              |
| Triple Buffer (GPU)  | ✅                | ✅✅            | ✅              |
