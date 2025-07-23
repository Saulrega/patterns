# Model-View-Controller (MVC)

MVC es un patrón de arquitectura que divide la aplicación en 3 componentes para mejorar la separación de responsabilidades.

## ¿Por qué es funcional este ejemplo?

- `Producto`: contiene los datos (modelo).
- `ProductoView`: muestra los datos al usuario.
- `ProductoController`: actúa como intermediario entre el modelo y la vista.

## Cuándo usarlo

- En aplicaciones con UI (web, escritorio, móvil).
- Cuando se quiere separar presentación, lógica y datos.
- Ideal para aplicaciones CRUD con interacción de usuario.

## Ventajas

- Claridad en responsabilidades.
- Fácil de mantener y testear.
- Permite cambiar la vista sin tocar la lógica.

## Desventajas

- Puede haber sobrecarga si no se abstrae bien.
- A veces el controller se convierte en *God Object*.
- En apps grandes puede necesitar sub-patrones (MVP, MVVM, etc.).

## Comparación

| Patrón | Separación de capas | UI reactiva | Testeabilidad |
|--------|----------------------|-------------|---------------|
| MVC    | Media/Alta           | Manual      | Alta          |
| MVVM   | Alta                 | Automática (data-binding) | Muy Alta |
| MVP    | Alta                 | Manual      | Alta          |
