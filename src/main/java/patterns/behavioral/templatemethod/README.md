# Template Method Pattern

Este patrón define la estructura de un algoritmo (el "template") en una clase base, permitiendo que las subclases implementen pasos específicos sin alterar el flujo general.

## ¿Por qué es funcional este ejemplo?

- `RecetaBebidaCaliente` define el proceso base de preparar una bebida.
- `RecetaCafe` y `RecetaTe` implementan los pasos personalizables.
- Se evita duplicar lógica como hervir agua o verter en taza.

## Cuándo usarlo

- Cuando varias clases comparten una lógica común estructural.
- Cuando necesitas garantizar una **secuencia fija de pasos** con variaciones controladas.
- Para cumplir con los principios DRY y Open/Closed.

## Ventajas

- Código reutilizable y estructurado.
- Las subclases solo deben preocuparse por lo que cambia.
- Permite usar "hooks" opcionales.

## Desventajas

- Más rigidez que Subclass Sandbox.
- No permite alterar el flujo general.

## Comparación

| Patrón               | Flujo fijo | Reutilización | Flexibilidad Subclase |
|----------------------|------------|----------------|------------------------|
| Template Method      | ✅         | ✅             | Medio                 |
| Subclass Sandbox     | ❌         | ✅             | ✅                    |
| if-else procedural   | ❌         | ❌             | ❌                    |
