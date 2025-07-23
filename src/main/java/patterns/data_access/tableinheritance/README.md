# Table Inheritance Pattern (Class Table Inheritance)

Este patrón representa una jerarquía de clases con múltiples tablas: una para la clase base y una para cada subclase. Las tablas se relacionan por clave primaria.

## ¿Por qué es funcional este ejemplo?

- `Empleado` es la clase base con tabla propia.
- `Ingeniero` y `Administrativo` tienen tablas separadas con columnas específicas.
- La reconstrucción del objeto se hace mediante joins lógicos (simulados con mapas).

## Cuándo usarlo

- Cuando cada subclase tiene muchos atributos únicos.
- Cuando necesitas integridad referencial estricta.
- Cuando quieres mantener el modelo relacional altamente normalizado.

## Ventajas

- Alta normalización de datos.
- Evita columnas nulas innecesarias.
- Se adapta bien a bases de datos relacionales formales.

## Desventajas

- Las consultas requieren joins.
- Inserciones y eliminaciones son más complejas.
- Puede ser excesivo si las subclases comparten mucho.

## Ejemplo de tablas reales:

**EMPLEADO**

| id | nombre  |
|----|---------|
| 1  | Carlos  |
| 2  | Ana     |

**INGENIERO**

| id | lenguaje |
|----|----------|
| 1  | Java     |

**ADMINISTRATIVO**

| id | departamento      |
|----|-------------------|
| 2  | Recursos Humanos  |
