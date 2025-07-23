# Table Data Gateway Pattern

Este patrón encapsula el acceso a una tabla de base de datos en una sola clase, que expone métodos para insertar, consultar, actualizar y eliminar filas.

## ¿Por qué es funcional este ejemplo?

- `ClienteGateway` representa una tabla completa (`clientes`).
- No hay una clase por fila que contenga lógica de acceso; toda la interacción con la "tabla" ocurre a través de este gateway.
- Se utiliza una estructura simulada para emular una tabla de base de datos.

## Cuándo usarlo

- Cuando se necesita control completo del acceso a SQL.
- Cuando quieres centralizar todo el acceso a una tabla específica.
- En aplicaciones legacy o de mantenimiento bajo.

## Ventajas

- Código directo y entendible.
- Centralización de lógica de persistencia por tabla.
- Compatible con SQL sin ORMs.

## Desventajas

- No modela bien la lógica de dominio.
- Difícil de escalar a modelos ricos o relaciones complejas.
- No favorece reutilización fuera del gateway.

## Comparación

| Patrón              | Unidad lógica    | Estilo        | Escalabilidad |
|---------------------|------------------|---------------|---------------|
| Table Data Gateway  | Tabla            | Procedural / estructurado | Media |
| DAO                 | Entidad          | OOP           | Alta          |
| Active Record       | Fila             | OOP + persistencia acoplada | Media |
| Repository          | Agregado / entidad | DDD / OOP | Alta |
