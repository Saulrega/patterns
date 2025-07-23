# Callback Pattern

El patrón Callback permite pasar una función para que se ejecute cuando una operación termina, evitando bloquear el flujo principal y desacoplando productor y consumidor de resultados.

## ¿Por qué es funcional este ejemplo?

- `AsyncProcessor` procesa datos en un thread separado.
- Invoca el callback cuando termina la tarea.
- El flujo principal sigue corriendo sin bloquearse.

## Cuándo usarlo

- En operaciones asíncronas (I/O, red, timers).
- En APIs de librerías para notificar al consumidor cuando hay resultado.
- En programación funcional y orientada a eventos.

## Ventajas

- Desacopla productor y consumidor.
- Evita bloqueo de la ejecución principal.
- Facilita procesamiento asíncrono simple.

## Desventajas

- Puede llevar a código difícil de leer en casos complejos (“callback hell”).
- Difícil de componer y encadenar en flujos largos (para eso conviene usar Promises o Futures).

## Comparación

| Técnica       | Asíncrono | Encadenable | Uso típico       |
|-------------|---------|-------------|-----------------|
| Callback       | Sí          | Parcial        | Lógica simple, handlers UI |
| Promises        | Sí         | Sí               | Flujos asíncronos en cadena |
| Futures           | Sí         | Sí               | APIs modernas, multi-threading |
