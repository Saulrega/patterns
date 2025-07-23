# Composite View Pattern

El patrón Composite View permite construir interfaces de usuario complejas a partir de componentes visuales más simples y reutilizables.

## ¿Por qué es funcional este ejemplo?

- `ViewComponent` es la interfaz base para todos los componentes visuales.
- `HeaderView`, `ContentView`, `FooterView` son vistas simples (hojas).
- `WebPageView` compone esas vistas y las renderiza como una estructura jerárquica.

## Cuándo usarlo

- Cuando se construyen UIs complejas que requieren estructura jerárquica.
- Cuando se quiere reutilizar componentes de UI y separar responsabilidades.

## Ventajas

- Composición flexible de vistas.
- Reutilización de componentes.
- Facilita mantenimiento y testeo de UI.

## Desventajas

- Puede volverse complejo si no se gestiona bien la jerarquía.
- Difícil de testear si se acopla lógica de negocio a la vista.

## Comparación

| Patrón           | Orientado a | Reutilización | Jerarquía | Uso típico            |
|------------------|-------------|----------------|-----------|------------------------|
| Composite View   | UI          | Alta           | Sí        | Web, desktop, Angular  |
| Composite        | Estructura  | Alta           | Sí        | Árboles de objetos     |
| MVC              | Separación  | Media          | No        | Apps bien estructuradas|
