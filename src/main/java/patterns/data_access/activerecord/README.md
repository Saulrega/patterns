# Active Record Pattern

Este patrón une datos y comportamiento en una misma clase. Cada objeto representa una fila en la base de datos y contiene métodos para guardarse, eliminarse y buscarse a sí mismo.

## ¿Por qué es funcional este ejemplo?

- `Cliente` representa una fila con comportamiento.
- Incluye métodos `save()`, `delete()`, `findById()`, y `findAll()` directamente en la clase.
- El acceso a datos está acoplado al modelo, típico en este patrón.

## Cuándo usarlo

- Cuando la aplicación es CRUD y no muy compleja.
- En frameworks como Rails, Laravel o Django (ORM incluido).
- Cuando no se necesita separar dominio de persistencia.

## Ventajas

- Muy simple y directo.
- Bajo esfuerzo de desarrollo.
- Fácil de entender para principiantes.

## Desventajas

- Acopla lógica de negocio y acceso a datos.
- Escalabilidad limitada para dominios complejos.
- Difícil de probar y extender en aplicaciones grandes.

## Comparación

| Patrón        | Nivel de abstracción | Separación de capas | Escalabilidad |
|---------------|----------------------|----------------------|---------------|
| Active Record | Bajo                 | Baja                 | Baja/Media    |
| DAO           | Medio                | Alta                 | Alta          |
| Repository    | Alto                 | Muy Alta             | Alta          |
