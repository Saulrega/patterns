# Table Module Pattern

Este patrón encapsula toda la lógica relacionada con una tabla de base de datos en una única clase que opera sobre colecciones de datos tabulares.

## ¿Por qué es funcional este ejemplo?

- `EmpleadoTableModule` representa toda la lógica relacionada con la tabla `empleados`.
- No hay objetos "autónomos" por fila. En su lugar, se usan listas completas.
- Operaciones como `calcularSalarioTotal()` o `filtrar empleados` se hacen a nivel del módulo, no de la entidad.

## Cuándo usarlo

- En sistemas estructurados o funcionales (ej: VB, Python procedural, JavaScript simple).
- En herramientas de análisis o reportes por tabla.
- Cuando no necesitas una capa rica de dominio u OOP.

## Ventajas

- Simplicidad.
- Centralización de lógica.
- Útil para procesamiento por lotes y reportes.

## Desventajas

- No es orientado a objetos.
- Difícil de extender o aplicar polimorfismo.
- Requiere mantener consistencia manual.

## Comparación

| Patrón             | Unidad lógica  | Estilo        |
|--------------------|----------------|---------------|
| Table Module       | Tabla completa | Estructurado  |
| Row Data Gateway   | Fila           | Orientado a objetos |
| Active Record      | Fila           | OOP con lógica persistente |
