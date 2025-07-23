# Health Check Pattern

Este patrón permite que los servicios expongan su estado de salud para ser monitoreados por balanceadores de carga, orquestadores o sistemas externos.

## ¿Por qué es funcional este ejemplo?

- Cada servicio implementa `HealthIndicator` y decide si está saludable.
- `HealthCheckAggregator` consulta a cada uno y reporta su estado.
- Simula cómo se integrarían servicios reales con Kubernetes o sistemas de monitoreo.

## Cuándo usarlo

- En microservicios que deben ser reiniciados si fallan.
- Cuando necesitas automatizar decisiones de infraestructura.
- En sistemas distribuidos con múltiples dependencias críticas.

## Ventajas

- Mejora la confiabilidad del sistema.
- Permite respuestas automáticas ante fallos.
- Facilita el monitoreo.

## Desventajas

- Puede generar falsas alarmas si no se afina.
- Requiere buena implementación para no ser una carga adicional.

## Comparación

| Enfoque                | Automático | Apto para monitoreo | Requiere infraestructura |
|------------------------|------------|----------------------|---------------------------|
| Health Check Pattern   | ✅         | ✅                   | ✅                        |
| Logs manuales          | ❌         | ❌                   | ❌                        |
| Ping HTTP básico       | ✅         | ❌                   | ❌                        |
