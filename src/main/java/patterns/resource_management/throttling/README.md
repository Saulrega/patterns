# Throttling Pattern

El patrón Throttling controla la cantidad de peticiones o acciones permitidas en un período de tiempo, previniendo la sobrecarga de recursos y protegiendo contra abusos.

## ¿Por qué es funcional este ejemplo?

- `Throttler` permite máximo 5 requests por segundo.
- Las requests que superan ese límite se rechazan.
- Reinicia el conteo en cada ventana de tiempo.

## Cuándo usarlo

- Cuando se quiere limitar el tráfico entrante en APIs públicas.
- Cuando tus operaciones consumen recursos limitados y quieres prevenir saturación.
- En sistemas donde los clientes pueden abusar o sobrecargar la infraestructura.

## Ventajas

- Protege estabilidad del sistema.
- Controla uso de recursos de forma predecible.
- Mejora experiencia de usuario evitando caídas por overload.

## Desventajas

- Puede rechazar solicitudes legítimas si el umbral está mal calibrado.
- Requiere monitoreo y ajuste según demanda real.

## Comparación

| Técnica            | Controla ritmo | Rechaza exceso | Bufferiza solicitudes | Uso típico               |
|--------------------|---------------|---------------|----------------------|------------------------|
| Throttling          | Sí             | Sí             | No                   | Limitar rate de APIs    |
| Queue / Buffer       | Parcial        | No             | Sí                   | Balancear picos de carga |
| Circuit Breaker     | Parcial        | Sí             | No                   | Evitar fallas en cascada  |
