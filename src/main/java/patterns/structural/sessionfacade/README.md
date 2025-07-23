# Session Facade Pattern

El Session Facade Pattern centraliza la lógica de negocio en una fachada de sesión (Session Bean, servicio o clase de aplicación) para exponer una API simple y estable a clientes y capas de presentación.

## ¿Por qué es funcional este ejemplo?

- `OrderFacade` coordina operaciones de `OrderDAO` e `InventoryService`.
- El cliente solo interactúa con la fachada (`placeOrder`), sin conocer los detalles internos.
- Se reduce el acoplamiento y se mejora la mantenibilidad.

## Cuándo usarlo

- Cuando se necesita orquestar múltiples objetos de negocio en un solo punto de acceso.
- Cuando se quiere reducir dependencias directas entre capas de presentación y lógica de negocio.
- Cuando se necesita un punto central para aplicar transacciones, seguridad o logs.

## Ventajas

- Desacopla cliente de lógica interna.
- Facilita mantenimiento, testing y evolución.
- Provee un punto de entrada único para operaciones de negocio.

## Desventajas

- Puede volverse un "dios" si crece demasiado sin modularizar.
- Agrega una capa más al diseño.

## Comparación

| Patrón         | Orquesta subsistemas | Punto de acceso único | Uso típico               |
|----------------|---------------------|----------------------|-------------------------|
| Session Facade | Sí                  | Sí                   | EJB, servicios de app   |
| Facade         | Sí                  | Sí                   | Subsistemas genéricos   |
| Service Layer  | Sí                  | Parcial              | Arquitectura de dominio |
