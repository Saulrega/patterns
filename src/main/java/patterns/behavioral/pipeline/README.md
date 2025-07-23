# Pipeline Pattern

El patrón Pipeline permite encadenar múltiples etapas (filtros o tareas) para transformar datos secuencialmente de forma modular y reutilizable.

## ¿Por qué es funcional este ejemplo?

- Cada etapa (`Tarea`) implementa una transformación simple.
- `Pipeline` permite agregar tareas dinámicamente.
- La entrada fluye a través de cada tarea, formando una cadena de procesamiento.

## Cuándo usarlo

- Procesamiento de texto, validación, middleware, filtros de seguridad.
- Pipelines de datos, imágenes, compiladores, stream processors.
- Cuando necesitas componer lógicamente pasos reutilizables.

## Ventajas

- Alta modularidad y reutilización.
- Flujo de datos claro y mantenible.
- Permite componer operaciones complejas de forma declarativa.

## Desventajas

- Puede ser difícil de depurar si hay muchos pasos.
- Si no se gestiona bien, puede ser rígido para entradas dinámicas.

## Comparación

| Enfoque           | Modular | Reutilizable | Encadenable |
|-------------------|---------|--------------|-------------|
| Pipeline Pattern  | ✅      | ✅           | ✅          |
| Código procedural | ❌      | ❌           | ❌          |
| Builder Pattern   | ✅      | ✅           | ✅ (pero más estructural) |
