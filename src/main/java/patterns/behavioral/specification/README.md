# Specification Pattern

Este patrón encapsula una lógica condicional en objetos que pueden ser reutilizados, combinados y evaluados de manera declarativa.

## ¿Por qué es funcional este ejemplo?

- `Specification<T>` define una interfaz simple con lógica compuesta (`and`, `or`, `not`).
- Se crean reglas como `EsMayorDeEdad` y `EsClientePremium` de forma desacoplada.
- Se combinan fácilmente para crear expresiones complejas.

## Cuándo usarlo

- Reglas de negocio que cambian frecuentemente.
- Filtros dinámicos en memoria o persistencia.
- Lógica de validación compleja y reutilizable.

## Ventajas

- Reutilización de reglas.
- Separación de lógica de negocio.
- Alta composición y expresividad.

## Desventajas

- Puede generar muchas clases pequeñas si se abusa.
- No tiene soporte nativo para optimización (a menos que se integre con consultas como JPA Criteria API).

## Comparación

| Enfoque                  | Componibilidad | Legibilidad | Reutilización |
|--------------------------|----------------|-------------|----------------|
| Specification Pattern    | ✅             | ✅          | ✅             |
| If-else directos         | ❌             | ❌          | ❌             |
| Predicados lambda (Java) | ✅             | Medio       | ✅             |
