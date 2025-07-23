# Optimistic Offline Lock Pattern

Este patrón se utiliza para evitar conflictos de escritura concurrentes sin usar bloqueos. Se basa en verificar si los datos fueron modificados entre la lectura y el intento de guardado.

## ¿Por qué es funcional este ejemplo?

- Dos usuarios leen el mismo producto.
- El primero lo actualiza con éxito.
- El segundo intenta hacerlo con una versión antigua → falla.
- Se evita pérdida de datos sin necesidad de locks.

## Cuándo usarlo

- En aplicaciones donde la contención concurrente es baja.
- Ideal para APIs REST y sistemas distribuidos.
- No bloquea recursos, escala bien y evita inconsistencias silenciosas.

### Ejemplos:

- Formularios de edición en aplicaciones administrativas.
- Aplicaciones de gestión de inventarios
- Agendas compartidas / Calendarios

## Cómo se implementa

- Se añade un campo `version` al modelo.
- Antes de actualizar, se compara la versión del objeto con la de la base.
- Si no coincide, se lanza un error de concurrencia.
