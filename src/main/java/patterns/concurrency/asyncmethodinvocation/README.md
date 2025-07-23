# Async Method Invocation Pattern

El Async Method Invocation Pattern permite invocar métodos de forma asíncrona, devolviendo un objeto `Future` que representa el resultado eventual de la operación.

## ¿Por qué es funcional este ejemplo?

- El cliente no se bloquea al invocar el método.
- El cálculo corre en segundo plano usando `ExecutorService`.
- El resultado se obtiene más tarde usando `future.get()`.

## Cuándo usarlo

- Cuando se quiere mejorar la responsividad de aplicaciones.
- Para paralelizar tareas costosas.
- En arquitecturas orientadas a concurrencia.

## Ventajas

- Mejora rendimiento y uso de recursos.
- Encapsula ejecución asíncrona en APIs declarativas.
- Reduce riesgo de errores de sincronización.

## Desventajas

- Se puede bloquear si se llama a `get()` de forma indiscriminada.
- Manejo de excepciones y cancelaciones requiere cuidado.

## Comparación

| Técnica         | Asíncrono | Control de resultado | Seguro en concurrencia |
|--------------|---------|------------------|-----------------|
| Async Method Invocation | Sí         | Sí                  | Sí              |
| Llamada directa         | No        | N/A                  | No              |
| Active Object           | Sí         | Parcial               | Parcial          |
