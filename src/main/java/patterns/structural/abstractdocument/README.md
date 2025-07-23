# Abstract Document Pattern

Este patrón permite definir objetos con propiedades dinámicas y fuertemente tipadas usando composición sobre un mapa de propiedades (`Map<String, Object>`).

## ¿Por qué es funcional este ejemplo?

- `AbstractDocument` encapsula el mapa de propiedades.
- `HasModel`, `HasPrice` exponen propiedades tipadas como interfaces.
- `Car` combina interfaces para formar un objeto flexible y extensible.

## Cuándo usarlo

- Cuando se necesita modelar entidades con propiedades variables.
- Cuando se trabaja con datos semiestructurados o dinámicos.
- Cuando se quiere evitar jerarquías rígidas.

## Ventajas

- Extensible sin modificar clases.
- Bajo acoplamiento.
- Basado en composición.

## Desventajas

- Menor seguridad de tipos en tiempo de compilación.
- Puede ser más complejo de seguir si se abusa.

## Comparación

| Técnica         | Tipado Estricto | Extensibilidad | Dinámico | Uso típico                     |
|------------------|------------------|----------------|----------|-------------------------------|
| Herencia         | Alta             | Baja           | No       | Modelado fijo                 |
| Abstract Document| Media            | Alta           | Sí       | Modelado dinámico             |
| DTO plano        | Alta             | Media          | No       | Transporte de datos simple    |
