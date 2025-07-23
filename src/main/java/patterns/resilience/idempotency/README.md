# Idempotency Pattern

El Idempotency Pattern asegura que múltiples ejecuciones de la misma operación (identificada por una clave única) producen el mismo efecto, protegiendo la integridad de datos frente a reintentos.

## ¿Por qué es funcional este ejemplo?

- Usa un mapa de claves idempotentes para devolver el mismo resultado a requests repetidos.
- Garantiza que no se creen órdenes duplicadas en caso de retries.

## Cuándo usarlo

- Cuando la red es inestable y los clientes podrían reintentar.
- En operaciones críticas que modifican el estado (pagos, creación de recursos únicos).
- Cuando se necesita garantizar **exactamente** o al menos la percepción de idempotencia para el cliente.

## Ventajas

- Evita duplicación de recursos y datos.
- Mejora confiabilidad de APIs ante reintentos automáticos (ej: Retry Pattern).
- Facilita recuperación en escenarios de error.

## Desventajas

- Requiere almacenamiento y gestión de claves idempotentes.
- Puede crecer el storage si no se limpian las claves antiguas.

## Comparación

| Técnica        | Garantiza efecto único | Evita duplicados | Introduce latencia | Uso típico             |
|--------------|---------------------|----------------|----------------|--------------------|
| Idempotency    | Sí                  | Sí              | No              | APIs, pagos, pedidos  |
| Retry           | No                  | No              | Sí              | Fallas transitorias    |
| Fallback        | Parcial             | Parcial         | Sí              | Datos de respaldo     |
