# Curiously Recurring Template Pattern (CRTP)

CRTP es un patrón donde una clase hereda de una clase genérica parametrizada por sí misma. Esto permite retornar el tipo derivado en métodos fluentes sin perder tipado.

## ¿Por qué es funcional este ejemplo?

- `FluentBase<T>` define métodos fluentes genéricos.
- `UserBuilder` y `AdminBuilder` heredan pasando su propio tipo como parámetro.
- Esto permite encadenamiento fluido sin perder el tipo real (sin casting).

## Cuándo usarlo

- Cuando se quiere construir APIs de método fluido con herencia.
- Cuando se necesita que las subclases puedan extender comportamiento fluido.
- Cuando se quiere preservar el tipo exacto en métodos genéricos encadenados.

## Ventajas

- Fluidez sin perder tipado.
- Ideal para APIs genéricas o jerarquías extensibles.
- Evita errores de casting y boilerplate innecesario.

## Desventajas

- Puede ser confuso de leer al principio (“¿por qué se pasa a sí mismo?”).
- No tiene soporte nativo en todos los lenguajes (aunque Java lo permite).

## Comparación

| Técnica       | Tipado Fluido | Herencia | Reutilizable | Uso típico                   |
|---------------|---------------|----------|--------------|------------------------------|
| CRTP          | Sí            | Sí       | Alta         | Builders, DSLs, APIs fluent  |
| Builder simple| Sí            | No       | Media        | Creación paso a paso         |
| Generics puros| Parcial       | Depende  | Alta         | Métodos utilitarios genéricos|
