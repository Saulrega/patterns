# Idempotent Consumer Pattern

El patrón Idempotent Consumer garantiza que el procesamiento de un mensaje duplicado no cause efectos secundarios adicionales, asegurando la integridad de datos en sistemas de mensajería.

## ¿Por qué es funcional este ejemplo?

- Mantiene un registro de los `orderId` procesados.
- Ignora mensajes con `orderId` previamente procesado.
- Evita duplicados en lógica de negocio crítica.

## Cuándo usarlo

- Cuando se trabaja con sistemas de mensajería que garantizan *at-least-once delivery*.
- En operaciones donde los efectos secundarios deben ocurrir solo una vez (creación de pedidos, pagos).
- En arquitecturas distribuidas donde los duplicados son inevitables.

## Ventajas

- Protección contra reintentos y duplicados en la capa de consumidor.
- Garantiza consistencia e integridad de datos.
- Fácil de implementar y entender.

## Desventajas

- se necesita almacenar y mantener el estado de mensajes procesados (memoria, base de datos).
- Si la lista crece indefinidamente, se necesita estrategia de limpieza o expiración.

## Comparación

| Técnica              | Previene duplicados | Requiere estado | Uso típico                |
|---------------------|------------------|---------------|----------------------|
| Idempotent Consumer   | Sí                 | Sí              | Creación de pedidos, pagos |
| Simple Consumer         | No                | No              | Procesamiento no crítico  |
| Exactly-Once Delivery     | Sí               | Depende del broker | Sistemas financieros críticos |
