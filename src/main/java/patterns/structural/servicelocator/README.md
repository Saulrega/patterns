# Service Locator Pattern

El patrón Service Locator provee un registro central donde los clientes pueden obtener servicios sin conocer sus implementaciones reales, promoviendo el desacoplamiento.

## ¿Por qué es funcional este ejemplo?

- `ServiceLocator` mantiene un mapa de servicios registrados.
- Los clientes usan el locator para obtener servicios por nombre.
- No hay acoplamiento directo entre cliente y clase de servicio concreta.

## Cuándo usarlo

- Cuando se necesita registrar y resolver servicios dinámicamente.
- En aplicaciones grandes o legacy donde no usas frameworks de DI.
- Cuando se quiere centralizar configuración de dependencias.

## Ventajas

- Bajo acoplamiento entre cliente y servicio real.
- Centralización de gestión de dependencias.
- Fácil de usar y extender.

## Desventajas

- Puede ocultar dependencias, dificultando testing (por eso DI suele ser preferible).
- Puede volverse un "God Object" si se abusa.

## Comparación

| Patrón            | Centraliza dependencias | Facilita testing | Configuración declarativa | Uso típico           |
|-------------------|------------------------|------------------|-------------------------|----------------------|
| Service Locator   | Sí                    | Parcial          | No                      | Apps modulares/legacy |
| Dependency Injection | No                 | Sí               | Sí                      | Apps modernas        |
| Factory            | Parcial              | Parcial          | Parcial                 | Crear instancias     |
