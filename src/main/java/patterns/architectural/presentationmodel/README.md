# Presentation Model Pattern

Presentation Model desacopla el modelo de dominio de la vista, creando una clase intermedia que representa el estado y comportamiento visual de forma independiente.

## ¿Por qué es funcional este ejemplo?

- `Producto`: modelo puro de negocio.
- `ProductoPM`: agrega estado y formato para la presentación.
- `ProductoView`: representa el estado del PM sin lógica.

## Cuándo usarlo

- En apps donde la UI necesita lógica visual compleja (formateos, flags de selección, etc.).
- Cuando se quiere testear la presentación sin dependencias de frameworks.
- Cuando tu UI se deriva de objetos de negocio, pero no son 1:1.

## Ventajas

- Muy limpio y testeable.
- Vista completamente pasiva.
- Gran control sobre estado visual.

## Desventajas

- Más código por objeto visual.
- Puede haber duplicación si no se abstrae bien.
- No tan conocido, pocos frameworks lo aplican directamente.

## Comparación

| Patrón             | Estado visual en objeto | Binding automático | Testeabilidad |
|--------------------|--------------------------|---------------------|----------------|
| Presentation Model | Sí                      | No                  | Alta           |
| MVVM               | Sí (con commands)        | Sí (binding)        | Alta           |
| MVP                | No (estado va en Presenter) | No               | Alta           |
| MVC                | No                       | No                  | Media          |
