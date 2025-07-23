# Value Object Pattern

Un Value Object representa un concepto del dominio **sin identidad**, definido solo por sus atributos. Son inmutables, y dos instancias con los mismos valores son iguales.

## ¿Por qué es funcional este ejemplo?

- `Money` encapsula valor + moneda como un solo concepto del dominio.
- Es inmutable: no hay setters.
- La igualdad se basa en el valor y la moneda.

## Cuándo usarlo

- Cuando tu modelo requiere comparar objetos por contenido, no por identidad.
- Cuando se quiere encapsular reglas de dominio simples (ej: sumar dinero de la misma moneda).
- Cuando se necesita robustez frente a cambios no deseados (inmutabilidad).

## Ventajas

- Claridad de dominio.
- Facilita testing y reasoning del código.
- Inmutabilidad evita bugs de estado compartido.

## Desventajas

- Si es mutable, rompe el patrón (y el modelo puede volverse inconsistente).
- Necesita implementar equals/hashCode bien para funcionar en colecciones.

## Comparación

| Tipo          | Identidad | Igualdad por valor | Mutable | Uso típico             |
|---------------|------------|--------------------|---------|-----------------------|
| Value Object  | No         | Sí                 | No      | Money, Address, Date   |
| Entity        | Sí         | No                 | Sí      | Usuario, Pedido        |
| DTO           | No         | Opcional           | Sí/No   | Transporte de datos     |
