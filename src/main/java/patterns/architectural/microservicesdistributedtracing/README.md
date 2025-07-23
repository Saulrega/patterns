# Microservices - Distributed Tracing Pattern

Este patrón permite seguir una request que atraviesa múltiples servicios, asignándole un `traceId` único y `spanId`s por cada operación.

## ¿Por qué es funcional este ejemplo?

- `TraceContext` representa el contexto de tracing.
- `Tracer` simula la herramienta de observabilidad.
- `Frontend → ServiceA → ServiceB` mantienen y extienden el contexto.

## Cuándo usarlo

- En sistemas distribuidos donde no se sabe dónde está fallando algo.
- Cuando se necesita rastrear latencias extremo a extremo.
- En observabilidad avanzada con herramientas tipo Jaeger o Zipkin.

## Ventajas

- Visibilidad total del flujo de una request.
- Ayuda a detectar cuellos de botella y errores.
- Facilita troubleshooting en producción.

## Desventajas

- Agrega cierta complejidad y overhead.
- Depende de herramientas externas para visualización real.
- Puede volverse costoso si no se muestrea correctamente.

## Comparación

| Técnica              | Observabilidad | Overhead | Complejidad |
|----------------------|----------------|----------|-------------|
| Logging simple       | Baja           | Bajo     | Baja        |
| Distributed Tracing  | Alta           | Medio    | Media/Alta  |
| Monitoring tradicional | Media        | Bajo     | Media       |
