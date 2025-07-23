# Single Table Inheritance Pattern

Este patrón representa una jerarquía de clases usando una sola tabla de base de datos. Se distingue el tipo de entidad mediante una columna "discriminador" (`tipo`, `clase`, etc.).

## ¿Por qué es funcional este ejemplo?

- Se usan subclases `Ingeniero` y `Administrativo` que heredan de `Empleado`.
- Todas las instancias se almacenan en la misma "tabla simulada" (lista).
- Se distingue cada tipo con `getTipo()` como discriminador.

## Cuándo usarlo

- Cuando todas las subclases comparten atributos importantes.
- Cuando se quiere evitar joins entre múltiples tablas.
- Ideal para queries polimórficas: `SELECT * FROM empleados`.

## Ventajas

- Simplicidad y rendimiento en consultas.
- Fácil de implementar.
- Todo en una sola tabla.

## Desventajas

- Muchos campos nulos si las subclases son muy diferentes.
- La validación de campos específicos por subclase no se puede hacer a nivel SQL fácilmente.

## Ejemplo de tabla real:

| id | nombre  | tipo         | lenguaje | departamento |
|----|---------|--------------|----------|--------------|
| 1  | Carlos  | INGENIERO    | Java     | NULL         |
| 2  | Ana     | ADMINISTRATIVO | NULL     | Finanzas     |
| 3  | Lucía   | INGENIERO    | Python   | NULL         |
