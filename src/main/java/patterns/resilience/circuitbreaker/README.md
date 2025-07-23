# Circuit Breaker Pattern

El Circuit Breaker Pattern protege sistemas de fallas en cascada bloqueando llamadas a componentes externos cuando detecta repetidas fallas, y reintentando después de un período de enfriamiento.

## ¿Por qué es funcional este ejemplo?

- Tras 3 fallas consecutivas, el breaker **abre el circuito** y bloquea llamadas.
- Luego de 3 segundos, permite una llamada de prueba en estado **half-open**.
- Si la llamada de prueba es exitosa, **cierra** el circuito y reanuda el flujo normal.

## Cuándo usarlo

- Cuando tu sistema depende de recursos externos potencialmente fallables.
- Cuando se necesita proteger tu aplicación de sobrecarga de hilos o recursos.
- En arquitecturas de microservicios y sistemas distribuidos.

## Ventajas

- Previene fallas en cascada.
- Mantiene recursos locales disponibles.
- Mejora resiliencia y recuperación del sistema.

## Desventajas

- Añade complejidad de monitoreo y tuning.
- Mal configurado, puede provocar rechazos innecesarios.

## Comparación

| Técnica           | Previene cascada | Detecta fallas | Controla carga | Uso típico             |
|-------------------|----------------|-------------|---------------|---------------------|
| Circuit Breaker    | Sí             | Sí           | Parcial          | Componentes externos |
| Bulkhead             | Parcial         | No           | Sí              | Pooling y aislamiento |
| Retry               | No             | No            | No             | Reintentos de operación |
