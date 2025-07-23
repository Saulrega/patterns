# Model-View-Presenter (MVP)

MVP separa claramente la UI del dominio. La `View` es completamente pasiva, el `Presenter` hace toda la lógica, y el `Model` maneja los datos.

## ¿Por qué es funcional este ejemplo?

- `AuthModel`: encapsula la lógica de validación.
- `LoginView`: interfaz pasiva sin lógica.
- `LoginPresenter`: se encarga de todo el flujo.

## Cuándo usarlo

- Cuando se quiere testear toda la lógica de UI sin depender del framework.
- Ideal en apps desktop, Android, o cualquier UI con lógica moderada.
- Si usas TDD: el Presenter es tu lugar feliz.

## Ventajas

- Muy testeable (Presenter testea solo).
- Separación estricta de roles.
- Vista reemplazable sin tocar lógica.

## Desventajas

- Puede haber boilerplate innecesario en apps simples.
- Duplicación si no se reutiliza bien entre vistas/presenters.

## Comparación

| Patrón | Flujo | Vista pasiva | Testeabilidad | Complejidad |
|--------|-------|---------------|----------------|-------------|
| MVP    | Unidireccional | Sí            | Muy Alta       | Media       |
| MVC    | Bidireccional  | No            | Media          | Baja        |
| MVVM   | Binding/reactivo | Parcial     | Alta           | Media/Alta  |
| MVI    | Funcional y puro | Sí         | Muy Alta       | Alta        |
