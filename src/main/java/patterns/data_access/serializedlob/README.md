# Serialized LOB Design Pattern

Este patrón persiste entidades como objetos serializados (JSON, XML o binario) dentro de una columna tipo LOB (Large Object) en una base de datos relacional.

## ¿Por qué es funcional este ejemplo?

- El objeto `Cliente` se serializa como JSON y se almacena como string.
- La entidad simulada `ClienteEntity` representa cómo se vería en la base con un campo tipo `TEXT` o `BLOB`.
- La lógica de serialización está encapsulada en el repositorio.

## Cuándo usarlo

- Cuando el esquema del objeto cambia frecuentemente.
- Cuando necesitas guardar datos complejos en una base relacional sin romper el modelo.
- Para almacenar configuraciones, documentos, objetos anidados o logs.

## Ventajas

- Flexibilidad del esquema.
- Persistencia rápida de estructuras complejas.
- Puede convivir con otros modelos relacionales.

## Desventajas

- No puedes hacer consultas SQL internas sobre los campos.
- Requiere deserializar para acceder a los datos.
