# Factory Kit Pattern

Factory Kit es una variación flexible del patrón Factory, que usa funciones registradas para crear objetos en vez de usar herencia directa.

## ¿Por qué es funcional este ejemplo?

- `Weapon` es la interfaz común.
- `Sword`, `Bow` y `Axe` son implementaciones concretas.
- `WeaponFactory` registra `Supplier<Weapon>` para cada `WeaponType`.
- `App` configura la fábrica y la usa sin acoplarse a clases concretas.

## Cuándo usarlo

- Cuando se quiere una fábrica configurable en tiempo de ejecución.
- Cuando se necesita desacoplar el registro de tipos de la creación.
- Ideal para plugins, juegos, sistemas altamente dinámicos.

## Ventajas

- Altamente flexible y extensible.
- Permite registro y creación desacoplada.
- Uso moderno de funciones/lambdas.

## Desventajas

- Requiere Java 8+ para lambdas.
- Puede ser más difícil de debuggear si abusas de lambdas opacas.

## Comparación

| Patrón         | Registro Dinámico | Separación | Uso típico                      |
|----------------|-------------------|------------|---------------------------------|
| Factory Method | No                | Media      | Jerarquías simples              |
| Factory Kit    | Sí                | Alta       | Plugins, sistemas extensibles   |
| Abstract Factory | No              | Alta       | Familias de productos           |
