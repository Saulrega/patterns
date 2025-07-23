# Canonical Data Model Pattern

El Canonical Data Model define un modelo de datos intermedio y neutral para integrar múltiples sistemas heterogéneos, evitando la explosión de transformaciones punto a punto.

## ¿Por qué es funcional este ejemplo?

- Traducimos JSON (System A) y XML (System B) a un `CanonicalCustomer`.
- Unificamos la representación de cliente en un modelo común.
- Evitamos duplicar lógica de transformación entre cada par de sistemas.

## Cuándo usarlo

- Cuando integras múltiples sistemas heterogéneos (formatos, protocolos).
- En ESBs o hubs de integración.
- Cuando se necesita un modelo central de referencia.

## Ventajas

- Reduce número de transformaciones de N x N → N x 2.
- Facilita mantenimiento y consistencia.
- Aísla cambios de sistemas individuales del resto de la arquitectura.

## Desventajas

- Requiere diseño y gobernanza del modelo canónico.
- Puede introducir overhead si los sistemas externos cambian frecuentemente.

## Comparación

| Técnica          | Modelo común | Número de transformaciones | Uso típico            |
|---------------|--------------|------------------------|---------------------|
| Canonical Data Model | Sí           | N x 2                  | Integraciones grandes |
| P2P Mapping        | No            | N x (N-1)               | Pocos sistemas         |
| Anti-Corruption Layer | Parcial       | Parcial                 | Integración puntual    |
