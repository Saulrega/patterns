# Null Object Pattern

Este patrón evita el uso de `null` retornando una instancia por defecto que implementa la interfaz y realiza una acción neutra.

## ¿Por qué es funcional este ejemplo?

- Se evita el uso de condicionales como `if (obj != null)`.
- Se centraliza el comportamiento por defecto en una clase `MensajeNulo`.
- El código cliente no necesita preocuparse por el estado nulo del objeto.

## Cuándo usarlo

- Cuando una clase cliente espera siempre un objeto válido.
- Para evitar errores por `null` y mantener el flujo sin interrupciones.
- Cuando una acción "vacía" o sin efecto es válida.

## Ventajas

- Elimina la necesidad de comprobaciones por `null`.
- Aumenta la legibilidad y robustez del código.
- Facilita pruebas al no tener que manejar excepciones por nulos.

## Desventajas

- Puede ocultar errores lógicos si se usa sin un propósito claro.
- Introduce clases adicionales si se abusa.

## Comparación

| Enfoque              | Prevención de errores | Legibilidad | Escalabilidad |
|----------------------|------------------------|-------------|---------------|
| Null Object Pattern  | ✅                     | ✅          | ✅            |
| Null checks clásicos | ❌                     | ❌          | Medio         |
| Optional<T> (Java 8+) | ✅                    | ✅          | ✅            |
