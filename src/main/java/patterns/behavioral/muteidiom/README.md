# Mute Idiom

El Mute Idiom se utiliza para **suprimir intencionalmente excepciones secundarias**, por ejemplo al cerrar un recurso, para que no oculten el error principal.

## ¿Por qué es funcional este ejemplo?

- Simulamos un recurso que lanza una excepción al cerrarse.
- En el `finally`, se suprime la excepción con un bloque `try/catch` silencioso.
- Se evita que la excepción secundaria oculte el error original de la operación principal.

## Cuándo usarlo

- En bloques `finally` donde no debe interrumpirse el flujo.
- En recursos `AutoCloseable` que podrían lanzar excepciones al cerrar.
- Cuando el error importante ya fue lanzado y no debe ser reemplazado.

## Ventajas

- No se pierde la excepción principal.
- Mayor control de flujo en manejo de errores múltiples.
- Se evita mostrar errores irrelevantes al usuario.

## Desventajas

- Puede ocultar fallos si se abusa o se ignora sin log.
- No es ideal suprimir errores sin al menos registrar lo ocurrido.

## Comparación

| Enfoque                   | Prioriza excepción principal | Oculta errores secundarios | Riesgo de ignorar |
|---------------------------|------------------------------|-----------------------------|-------------------|
| Mute Idiom                | ✅                           | ✅                          | Medio             |
| try-with-resources        | ❌ (puede sobrescribir)       | ❌                          | Bajo              |
| Logging + propagación     | ✅                           | ❌                          | Bajo              |
