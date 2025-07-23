# Queue-Based Load Leveling Pattern

El patrón Queue-Based Load Leveling desacopla productores y consumidores de trabajo mediante una cola intermedia, nivelando la carga y protegiendo al backend de picos de tráfico.

## ¿Por qué es funcional este ejemplo?

- El productor encola tareas rápidamente sin bloquearse por el tiempo de procesamiento.
- El consumidor procesa tareas de la cola a ritmo controlado.
- Si hay un pico de tráfico, las tareas esperan en la cola en vez de saturar hilos o recursos.

## Cuándo usarlo

- Cuando el tráfico de entrada es irregular o en ráfagas.
- Cuando el procesamiento de cada unidad de trabajo es costoso.
- En arquitecturas de microservicios y orientadas a eventos.

## Ventajas

- Aumenta resiliencia ante picos.
- Mejora estabilidad del sistema.
- Facilita escalabilidad horizontal agregando más consumidores.

## Desventajas

- Introduce latencia entre producción y consumo.
- Necesita dimensionar correctamente la cola para evitar desbordes o acumulación excesiva.

## Comparación

| Técnica             | Desacopla productor-consumidor | Amortigua picos | Introduce latencia | Uso típico                  |
|---------------------|----------------------------|---------------|------------------|---------------------------|
| Queue-Based Load Leveling | Sí                     | Sí             | Sí               | Procesamiento batch, colas de trabajo |
| Direct Calls         | No                        | No             | No               | Llamadas rápidas en línea     |
| Bulkhead              | Parcial                  | Parcial        | No               | Aislamiento de recursos       |
