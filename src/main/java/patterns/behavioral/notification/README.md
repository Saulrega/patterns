# Notification Pattern

El patrón Notification permite recolectar múltiples errores o mensajes sin detener la ejecución, para analizarlos en conjunto al final del proceso.

## ¿Por qué es funcional este ejemplo?

- `Notificacion` actúa como contenedor de errores.
- `ValidadorCliente` agrega mensajes de error durante la validación.
- La lógica de negocio puede continuar y decidir qué hacer con los resultados.

## Cuándo usarlo

- Cuando necesitas validar múltiples campos y mostrar todos los errores a la vez.
- Para evitar múltiples excepciones secuenciales.
- En reglas de negocio que deben evaluarse por completo.

## Ventajas

- Permite continuar el flujo sin interrupciones.
- Separa el reporte de errores de la lógica de validación.
- Mejora la experiencia del usuario al mostrar todos los errores de una vez.

## Desventajas

- Mayor complejidad si se abusa.
- Puede ocultar errores graves si no se procesan adecuadamente.

## Comparación

| Enfoque                   | Continuación del flujo | Múltiples errores | Facilidad de uso |
|---------------------------|------------------------|-------------------|------------------|
| Notification Pattern      | ✅                     | ✅                | ✅               |
| Excepciones individuales  | ❌                     | ❌                | ✅               |
| Código defensivo por campo| ✅                     | ❌                | ❌               |
