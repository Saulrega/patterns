# Fallback Pattern

El patrón Fallback provee un mecanismo alternativo o respuesta degradada cuando la operación principal falla, manteniendo la continuidad del servicio y la experiencia del usuario.

## ¿Por qué es funcional este ejemplo?

- Si el `RemoteService` falla, `FallbackService` devuelve un valor por defecto.
- El sistema no lanza error crítico ni bloquea el flujo.
- La experiencia del usuario se mantiene, aunque sea con datos degradados.

## Cuándo usarlo

- Cuando se puede proveer datos de respaldo (cache, default) ante fallo de un recurso externo.
- Cuando la disponibilidad del sistema es más importante que la precisión absoluta de los datos.
- En sistemas de alta criticidad y experiencia del usuario.

## Ventajas

- Mejora resiliencia y disponibilidad.
- Preserva la experiencia del usuario ante fallas.
- Se combina bien con Circuit Breaker y Timeout.

## Desventajas

- se puede entregar datos incompletos o desactualizados.
- Si no se maneja cuidadosamente, podrías enmascarar fallas reales prolongadas.

## Comparación

| Técnica          | Ofrece respuesta | Reduce error crítico | Uso típico               |
|------------------|-----------------|---------------------|------------------------|
| Fallback          | Sí               | Sí                 | Cache, datos default      |
| Retry             | No               | Parcial             | Fallas transitorias       |
| Circuit Breaker   | No               | Sí                  | Falla componente externo  |
