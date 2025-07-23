# Money Pattern

El Money Pattern encapsula la representación de valores monetarios en un objeto inmutable que contiene **cantidad + moneda**, evitando errores comunes de manejo de dinero.

## ¿Por qué es funcional este ejemplo?

- `Money` encapsula lógica de suma, resta, multiplicación, comparación de moneda.
- Se valida consistencia de monedas antes de operar.
- Es inmutable y seguro para concurrencia.

## Cuándo usarlo

- Cuando manejás múltiples operaciones monetarias.
- Cuando tu dominio involucra varias monedas o cálculos contables.
- Cuando se quiere evitar lógica duplicada y errores con tipos primitivos.

## Ventajas

- Mayor seguridad de tipos y consistencia.
- Lógica centralizada en un solo lugar.
- Evita errores de redondeo y conversión de moneda.

## Desventajas

- Puede parecer "boilerplate" si tu sistema es muy pequeño.
- Si no usas bien las librerías de redondeo, se puede seguir teniendo errores.

## Comparación

| Técnica | Encapsula moneda | Previene errores | Operaciones seguras | Uso típico               |
|---------|------------------|------------------|---------------------|---------------------------|
| Money   | Sí               | Sí               | Sí                  | Bancos, ERP, contabilidad |
| BigDecimal | No            | No               | Parcial             | General-purpose numérico  |
| double   | No              | No               | No                  | Ejemplos simples          |
