# Staged Event-Driven Architecture (SEDA)

División del procesamiento en etapas con colas y thread pools propios, ideal para escalar procesamiento asincrónico y evitar cuellos de botella.

## ¿Por qué es funcional este ejemplo?

- Cada `Stage` tiene su cola y pool.
- Procesamiento desacoplado y asíncrono.
- Flujo controlado paso a paso.

## Cuándo usarlo

- Sistemas con miles de eventos concurrentes.
- Servidores web de alto tráfico, logs, ETL.
- Cuando se quiere aislar etapas con backpressure y control de concurrencia.

## Ventajas

- Alta escalabilidad controlada.
- Aislamiento entre etapas.
- Evita sobrecargas locales/globales.

## Desventajas

- Mayor complejidad estructural.
- Difícil trazabilidad si no se loguea bien.
- Sobrecarga de sincronización.

## Comparación

| Arquitectura | Control de concurrencia | Escalabilidad | Modularidad |
|--------------|--------------------------|---------------|-------------|
| SEDA         | Alta (por etapa)         | Muy alta      | Alta        |
| Event-Driven | Baja (común)             | Alta          | Alta        |
| Message Bus  | Media (por topic)        | Alta          | Media       |
