# Business Delegate Pattern

Business Delegate es un patrón estructural que desacopla la capa de presentación de la lógica de negocio, actuando como un intermediario que oculta la complejidad del acceso a servicios.

## ¿Por qué es funcional este ejemplo?

- `BusinessDelegate` maneja la interacción con `BusinessService`.
- `BusinessLookup` se encarga de resolver la instancia correcta del servicio.
- `Client` (la UI) solo conoce al delegate y no se acopla al servicio.

## Cuándo usarlo

- Cuando la lógica de negocio está distribuida o es compleja.
- Cuando se quiere desacoplar la UI del backend (en Java EE, Microservicios, etc).
- Cuando se necesita manejar errores, reintentos, logs, etc. de forma centralizada.

## Ventajas

- Desacopla UI de lógica de negocio.
- Mejora mantenibilidad y testabilidad.
- Centraliza el acceso y puede agregar comportamiento (caching, logs).

## Desventajas

- Puede agregar una capa innecesaria si la lógica es simple.
- Introduce más clases.

## Comparación

| Patrón             | Rol principal       | Acoplamiento | Uso típico                          |
|--------------------|---------------------|---------------|-------------------------------------|
| Business Delegate  | Mediador UI ↔ Servicio | Bajo        | Aplicaciones empresariales          |
| Service Locator    | Registro de servicios | Medio        | Resolución de dependencias dinámica |
| Facade             | Simplificación de API | Medio        | Interfaces unificadas               |
