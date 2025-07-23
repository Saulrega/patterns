# Bulkhead Pattern

El patrón Bulkhead aísla recursos (como hilos, conexiones o pools) en compartimentos estancos para evitar que la sobrecarga o falla en una parte del sistema afecte a las demás.

## ¿Por qué es funcional este ejemplo?

- Usa pools de hilos separados para servicio y reporting.
- Un pico en tareas de servicio no bloquea tareas de reporting.
- Cada compartimento tiene sus propios recursos controlados.

## Cuándo usarlo

- En sistemas concurrentes donde distintos tipos de tareas compiten por recursos.
- En microservicios para aislar clientes o flujos críticos.
- En aplicaciones resilientes que necesitan prevenir fallas en cascada.

## Ventajas

- Mejora la resiliencia y disponibilidad global del sistema.
- Previene el bloqueo total por saturación en un área.
- Permite priorizar recursos para tareas críticas.

## Desventajas

- Puede desperdiciar capacidad en compartimentos poco usados.
- Aumenta la complejidad de configuración y tuning de recursos.

## Comparación

| Técnica          | Aísla recursos | Previene cascada de fallas | Uso típico            |
|------------------|----------------|----------------------|----------------------|
| Bulkhead          | Sí              | Sí                  | Apps resilientes, microservicios |
| Throttling         | Parcial         | Parcial              | Limitar tasa de requests         |
| Circuit Breaker    | Parcial         | Sí                  | Falla en componentes externos    |
