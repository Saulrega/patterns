# Data Access Object (DAO) Pattern

El patrón DAO encapsula el acceso a datos y separa completamente la lógica de persistencia de la lógica de negocio.

## ¿Por qué es funcional este ejemplo?

- `UserDAO` define las operaciones CRUD estándar.
- `UserDAOImpl` implementa esas operaciones simulando una base de datos.
- `App` representa la capa de negocio usando el DAO sin acoplarse a la implementación.

## Cuándo usarlo

- Siempre que se trabaja con persistencia de datos.
- Cuando se quiere desacoplar la base de datos de la lógica de negocio.
- Cuando se quiere testear tu lógica sin base real.

## Ventajas

- Bajo acoplamiento entre capas.
- Facilita testeo y mocking.
- Reutilizable y mantenible.

## Desventajas

- Puede generar código repetitivo (salvo que uses un ORM o generadores).
- No resuelve lógica de negocio, solo acceso a datos.

## Comparación

| Técnica         | Persistencia | Desacopla lógica | Testeable | Uso típico               |
|------------------|--------------|-------------------|-----------|--------------------------|
| DAO              | Sí           | Sí                | Sí        | CRUD, acceso a BD        |
| Repository (DDD) | Sí           | Sí + dominio      | Sí        | Persistencia orientada a dominio |
| Active Record    | Sí           | No (mezcla modelo)| No        | ORMs como Rails, Laravel |
