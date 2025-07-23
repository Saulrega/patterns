# Exactly-Once Delivery Pattern

El patrón Exactly-Once Delivery asegura que cada mensaje se procese solo una vez, incluso ante reintentos o fallas de red, evitando duplicados y manteniendo la integridad del sistema.

## ¿Por qué es funcional este ejemplo?

- Mantiene un set de IDs de mensajes procesados.
- Ignora duplicados basándose en el ID único del mensaje.
- Protege la lógica de negocio de duplicaciones.

## Cuándo usarlo

- En sistemas críticos donde duplicar procesamiento es inaceptable (pagos, facturación, inventario).
- En sistemas distribuidos con brokers que solo garantizan at-least-once delivery.
- Cuando se necesita alta confiabilidad y consistencia en el flujo de datos.

## Ventajas

- Garantiza procesamiento único de cada mensaje.
- Reduce el riesgo de efectos colaterales indeseados.

## Desventajas

- Requiere mantener un registro de mensajes procesados (estado extra).
- Puede ser costoso en sistemas de gran volumen si no se gestiona la expiración de IDs.

## Comparación

| Garantía           | Puede duplicar | Puede perder | Procesamiento único |
|------------------|-------------|-------------|-----------------|
| At-Least-Once      | Sí          | No          | No                |
| At-Most-Once       | No          | Sí           | No                |
| Exactly-Once        | No          | No          | Sí                |
