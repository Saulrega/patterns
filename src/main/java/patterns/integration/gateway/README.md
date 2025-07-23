# Gateway Pattern

El Gateway Pattern define un componente que actúa como punto único de acceso a un sistema externo, normalizando la comunicación y protegiendo tu dominio de detalles de integración.

## ¿Por qué es funcional este ejemplo?

- `CustomerGateway` encapsula el acceso a `ExternalCustomerApi`.
- Traduce el JSON externo a un modelo interno (`Customer`).
- La `CustomerService` solo habla con el gateway, sin acoplarse a detalles de red.

## Cuándo usarlo

- Cuando integras sistemas externos o APIs de terceros.
- Cuando se quiere desacoplar tu dominio de cambios en interfaces externas.
- Cuando se necesita centralizar autenticación, transformaciones o resiliencia.

## Ventajas

- Bajo acoplamiento entre negocio y capa de integración.
- Facilita pruebas y mocking del gateway.
- Protege tu dominio de cambios en APIs externas.

## Desventajas

- Introduce capa adicional de código (mínimo overhead).
- Puede duplicar lógica si se crean muchos gateways sin consolidar.

## Comparación

| Técnica            | Normaliza acceso | Desacopla cliente | Uso típico           |
|-------------------|---------------|------------------|---------------------|
| Gateway Pattern      | Sí               | Sí                | Integración de APIs externas |
| Llamada directa        | No              | No                | Apps simples            |
| Ambassador Pattern     | Parcial          | Parcial             | Agrega resiliencia, circuit breaker |
