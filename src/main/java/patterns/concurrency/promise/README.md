# Promise Pattern

El Promise Pattern encapsula el resultado eventual de una operación asincrónica, permitiendo encadenar procesamiento sin callbacks anidados.

## ¿Por qué es funcional este ejemplo?

- `CompletableFuture.supplyAsync` ejecuta un cálculo en segundo plano.
- Usamos `thenApply` y `thenAccept` para encadenar pasos cuando la promesa se cumple.
- Evitamos bloqueo de hilos y código callback hell.

## Cuándo usarlo

- Procesamiento asincrónico que depende de resultados previos.
- Consultas remotas, operaciones de I/O, cálculos pesados.
- APIs concurrentes modernas en Java.

## Ventajas

- Código asincrónico más legible y mantenible.
- Encadenamiento fluido de pasos.
- Manejo robusto de errores con `exceptionally`.

## Desventajas

- Curva de aprendizaje inicial si se viene de programación sincrónica.
- Si no controlás bien excepciones, pueden propagarse de forma silenciosa.

## Comparación

| Técnica            | Encadenamiento | Manejo de errores | No bloqueante |
|-------------------|--------------|----------------|-------------|
| Promise / CompletableFuture | Sí               | Sí                | Sí             |
| Callback crudo            | No               | No               | Sí             |
| Future clásico (Java)      | No               | Parcial            | Parcial        |
