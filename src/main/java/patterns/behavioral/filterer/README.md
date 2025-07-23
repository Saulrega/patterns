# Filterer Pattern (Pipes and Filters)

El patrón Filterer permite aplicar múltiples filtros a una colección de objetos, facilitando la creación de pipelines de procesamiento de datos flexibles y reutilizables.

## ¿Por qué es funcional este ejemplo?

- Cada filtro implementa una interfaz común, lo que permite combinarlos fácilmente.
- Los filtros se pueden encadenar dinámicamente para formar pipelines complejos.
- La lógica de filtrado está separada de la lógica de negocio principal.

## Cuándo usarlo

- Cuando necesitas aplicar múltiples criterios de filtrado de manera flexible.
- Cuando deseas construir pipelines de procesamiento de datos reutilizables y escalables.
- Cuando buscas separar la lógica de filtrado de la lógica de negocio principal.

## Ventajas

- Alta flexibilidad y reutilización de código.
- Facilita la adición o modificación de filtros sin afectar otras partes del sistema.
- Mejora la mantenibilidad y escalabilidad del código.

## Desventajas

- Puede aumentar la complejidad si se utilizan muchos filtros.
- Requiere una planificación cuidadosa para evitar redundancias o conflictos entre filtros.

## Comparación

| Enfoque              | Flexibilidad | Reutilización | Complejidad |
|----------------------|--------------|---------------|-------------|
| Filterer Pattern     | ✅           | ✅            | Media       |
| Condicionales anidados | ❌         | ❌            | Alta        |
| Filtros hardcodeados | ❌           | ❌            | Baja        |
