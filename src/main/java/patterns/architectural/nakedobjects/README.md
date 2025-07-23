# Naked Objects

Naked Objects es un patrón donde la UI se genera automáticamente a partir de objetos del dominio, sin necesidad de capas adicionales.

## ¿Por qué es funcional este ejemplo?

- `Cliente` expone directamente comportamiento público.
- `ClienteConsoleUI` actúa como framework: consume el objeto y lo usa tal cual.
- No hay controladores, servicios, ni adaptadores.

## Cuándo usarlo

- En sistemas CRUD centrados en dominio.
- Donde se quiere reducir el código repetido de UI.
- En herramientas internas, backoffice, prototipos.

## Ventajas

- Menos código de UI.
- Muy centrado en el dominio.
- Ideal para generar interfaces rápidamente.

## Desventajas

- No es flexible en términos de UX.
- Muy dependiente de un framework que entienda los objetos.
- Difícil de adaptar a UI modernas o móviles.

## Comparación

| Patrón          | Código UI | Flexibilidad UI | Complejidad |
|------------------|-----------|------------------|-------------|
| Naked Objects    | Muy bajo  | Baja             | Muy baja    |
| MVC              | Medio     | Alta             | Media       |
| MVVM             | Medio/Alto| Media/Alta       | Alta        |
| MVI              | Alto      | Alta             | Alta        |
