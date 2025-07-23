# Retry Pattern

El Retry Pattern reintenta operaciones fallidas ante errores transitorios, mejorando resiliencia frente a fallos de red, servicios externos saturados o problemas temporales.

## ¿Por qué es funcional este ejemplo?

- Intenta 5 veces como máximo la llamada a un servicio que falla intermitentemente.
- Entre cada intento espera 1 segundo (delay entre reintentos).
- Si tras 5 intentos no logra éxito, falla definitivamente.

## Cuándo usarlo

- Cuando se esperan que las fallas sean transitorias (problemas de red, congestión temporal).
- Cuando la operación es **idempotente** (repetirla no causa efectos colaterales).
- Al interactuar con sistemas externos fuera de tu control.

## Ventajas

- Mayor robustez y confiabilidad ante fallas intermitentes.
- Reduce incidentes causados por problemas temporales en infraestructura.

## Desventajas

- Si la operación no es idempotente, se puede producir duplicados o inconsistencias.
- Reintentar indefinidamente puede enmascarar problemas reales (por eso siempre configurá límites).

## Comparación

| Técnica         | Previene cascada | Maneja fallas transitorias | Introduce latencia | Uso típico             |
|----------------|----------------|----------------------|------------------|---------------------|
| Retry             | Parcial         | Sí                  | Sí               | Errores de red      |
| Circuit Breaker     | Sí              | Parcial             | Parcial            | Falla de componentes externos |
| Queue-Based Load Leveling | Parcial  | Parcial              | Sí               | Desacoplar flujo y procesamiento |
