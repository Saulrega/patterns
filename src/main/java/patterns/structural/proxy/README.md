# Proxy Pattern

El patrón Proxy provee un sustituto para un objeto real, controlando su acceso y permitiendo agregar funcionalidades adicionales como control de acceso, caching o lazy loading.

## ¿Por qué es funcional este ejemplo?

- `ProxyImage` implementa la misma interfaz que `RealImage`.
- Retrasa la carga real de la imagen hasta que se necesita (`display`).
- Controla la creación del objeto pesado internamente.

## Cuándo usarlo

- Cuando un objeto es pesado de crear o cargar y se quiere retrasar su inicialización.
- Cuando se necesita agregar seguridad o control de acceso.
- Cuando se quiere manejar objetos remotos como locales.

## Ventajas

- Control total sobre el acceso al objeto real.
- Permite agregar comportamiento adicional sin cambiar la clase real.
- Mejora rendimiento y uso de recursos en objetos pesados.

## Desventajas

- Aumenta complejidad de diseño.
- Puede introducir latencia adicional si no se gestiona bien.

## Comparación

| Patrón   | Agrega capa intermedia | Lazy loading | Control de acceso | Uso típico            |
|-----------|----------------------|---------------|-------------------|----------------------|
| Proxy     | Sí                   | Sí           | Sí               | AOP, seguridad, caching |
| Decorator | Sí                   | No            | Parcial           | Añadir comportamiento |
| Facade    | Sí                   | No            | No               | Simplificar subsistema  |
