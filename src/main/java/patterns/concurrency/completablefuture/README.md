# CompletableFuture Pattern

El CompletableFuture Pattern extiende el concepto de Future para soportar encadenamiento fluido de pasos asincrónicos, composición de tareas y manejo de errores.

## ¿Por qué es funcional este ejemplo?

- `supplyAsync()` ejecuta la tarea en segundo plano.
- Usamos `thenApply` y `thenAccept` para transformar y consumir resultados.
- `exceptionally` maneja errores de forma elegante.

## Cuándo usarlo

- Procesamiento asincrónico con pasos encadenados.
- Coordinación de múltiples tareas (combinar, correr en paralelo).
- Integrar lógica funcional en concurrencia moderna de Java.

## Ventajas

- API fluida y legible.
- Manejo robusto de errores.
- No bloqueante y completamente asincrónico.

## Desventajas

- Internamente usa ForkJoinPool común, se puede necesitar customizar pools en escenarios avanzados.
- Curva de aprendizaje si se viene de modelo `Future` clásico.

## Comparación

| Técnica                | Encadenamiento | Manejo de errores | No bloqueante |
|---------------------|--------------|----------------|-------------|
| CompletableFuture     | Sí               | Sí                 | Sí             |
| Future clásico             | No              | Parcial             | Parcial        |
| Callback crudo             | Parcial         | No                  | Sí             |
