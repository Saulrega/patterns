# Model-View-ViewModel (MVVM)

MVVM separa completamente la vista de la lógica, delegando la manipulación del estado al `ViewModel`, que expone datos reactivos para que la vista se actualice automáticamente.

## ¿Por qué es funcional este ejemplo?

- `SesionModel`: gestiona el estado de sesión.
- `SesionViewModel`: transforma ese estado y expone el valor observable.
- `SesionConsoleView`: escucha cambios y se actualiza.

## Cuándo usarlo

- Cuando usas frameworks con data-binding (Angular, Vue, WPF).
- Si se quiere una UI reactiva sin tener lógica en la vista.
- Ideal para componentes complejos con lógica reutilizable.

## Ventajas

- Lógica desacoplada de la vista.
- Ideal para testear sin tocar la UI.
- Actualización automática de la vista (si hay binding real).

## Desventajas

- Sin data-binding nativo puede ser verboso.
- Difícil trazar flujos si hay muchos bindings cruzados.
- Puede haber duplicación si no se organiza bien.

## Comparación

| Patrón | Data-binding | Vista reactiva | Testeabilidad | Complejidad |
|--------|---------------|----------------|----------------|-------------|
| MVVM   | Sí            | Sí             | Alta           | Media/Alta  |
| MVP    | No            | Manual         | Alta           | Media       |
| MVC    | No            | Manual         | Media          | Baja        |
| MVI    | No            | Sí (via reducer) | Muy Alta     | Alta        |
