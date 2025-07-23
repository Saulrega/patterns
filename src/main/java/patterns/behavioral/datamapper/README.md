# Data Mapper Pattern

Este patrón separa la lógica de negocio del código que accede a la base de datos. Es útil cuando necesitas mantener tu modelo de dominio **libre de lógica de persistencia**.

## ¿Por qué es funcional este ejemplo?

- La clase `Usuario` no tiene ninguna dependencia con la base de datos.
- `UsuarioMapper` maneja todas las operaciones CRUD de forma centralizada.
- Permite cambiar fácilmente el backend sin afectar el modelo.

## Cuándo usarlo

- En arquitecturas en capas o DDD.
- Cuando usas un repositorio por separado de tus modelos.
- Cuando necesitas mantener la lógica de negocio aislada.

## Ventajas

- Bajo acoplamiento entre dominio y persistencia.
- Fácil de testear y mantener.
- Puedes cambiar el sistema de almacenamiento sin afectar el modelo.

## Desventajas

- Más código por mantener.
- Puede parecer innecesario en aplicaciones pequeñas.

## Comparación

| Enfoque              | Dominio sin persistencia | Control sobre SQL | Reutilizable |
|----------------------|---------------------------|--------------------|--------------|
| Data Mapper          | ✅                        | ✅                 | ✅           |
| Active Record        | ❌                        | ❌ (está acoplado) | ❌           |
| Repository Pattern   | ✅                        | ✅                 | ✅           |
