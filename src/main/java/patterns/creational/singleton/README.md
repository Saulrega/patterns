# Singleton Pattern

El patrón Singleton asegura que una clase tenga una única instancia y proporciona un punto de acceso global a ella.

## ¿Por qué es funcional este ejemplo?

- `Logger` tiene constructor privado.
- `getInstance()` garantiza una sola instancia (con sincronización).
- `App` demuestra que ambas llamadas devuelven el mismo objeto.

## Cuándo usarlo

- Cuando una sola instancia debe coordinar acciones en todo el sistema.
- Ej: Logging, caches, config, thread pools.

## Ventajas

- Control global de acceso a una instancia.
- Lazy initialization (en la versión mostrada).
- Menor uso de recursos si se usa correctamente.

## Desventajas

- Dificulta testing (mocking, inyección).
- Introduce estado global oculto.
- No es escalable si se abusa.

## Comparación

| Patrón        | Instancia única | Lazy | Thread-safe | Uso típico                    |
|---------------|------------------|------|-------------|-------------------------------|
| Singleton     | Sí               | Sí   | Sí           | Logger, configuración         |
| Monostate     | No (pero mismo estado) | N/A | Sí   | Configuración compartida      |
| Multiton      | Por clave        | Sí   | Depende      | Por tipo/entidad              |
