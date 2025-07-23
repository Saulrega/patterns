# Partial Response Pattern

Este patrón permite que el cliente indique qué campos desea recibir de una entidad, optimizando la respuesta y evitando el envío de datos innecesarios.

## ¿Por qué es funcional este ejemplo?

- `UsuarioService` permite seleccionar campos dinámicamente.
- `App.java` simula una petición con parámetros de campos específicos.
- La salida se genera en JSON mostrando solo los campos solicitados.

## Cuándo usarlo

- APIs REST o GraphQL.
- Cuando se necesita controlar el tamaño de las respuestas.
- Para personalizar la experiencia de usuarios móviles o con bajo ancho de banda.

## Ventajas

- Reducción del tamaño de la respuesta.
- Mejora de rendimiento en red.
- Control del consumo de datos sensibles o innecesarios.

## Desventajas

- Mayor complejidad del lado del servidor.
- Riesgo de inconsistencias si no se documenta bien qué campos están disponibles.

## Comparación

| Enfoque                  | Personalización | Tamaño respuesta | Mantenimiento |
|--------------------------|------------------|------------------|---------------|
| Partial Response Pattern | ✅               | ✅               | Medio         |
| Respuesta fija completa  | ❌               | ❌               | Bajo          |
| GraphQL                  | ✅               | ✅               | Alto          |
