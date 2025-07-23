# Competing Consumers Pattern

El patrón Competing Consumers usa múltiples consumidores leyendo desde la misma cola de mensajes para balancear carga y escalar el procesamiento en paralelo.

## ¿Por qué es funcional este ejemplo?

- Los mensajes se distribuyen entre 3 consumidores (workers).
- Cada consumidor procesa un mensaje único, compitiendo por la próxima tarea disponible.
- Escalar es tan simple como agregar más workers.

## Cuándo usarlo

- Cuando se necesita procesar grandes volúmenes de mensajes rápidamente.
- En pipelines de datos y jobs batch.
- En arquitecturas de microservicios con procesamiento paralelo.

## Ventajas

- Incrementa throughput al procesar mensajes en paralelo.
- Balancea carga automáticamente entre consumidores.
- Escala horizontalmente agregando más instancias.

## Desventajas

- No garantiza orden de procesamiento global.
- Puede requerir coordinación extra si se necesita consistencia de estado compartido.

## Comparación

| Técnica             | Procesamiento paralelo | Mantiene orden global | Uso típico            |
|--------------------|-------------------|---------------------|----------------------|
| Competing Consumers   | Sí                  | No                    | Procesamiento de tareas |
| Single Consumer         | No                 | Sí                     | Workflows secuenciales   |
| Pub/Sub                 | Parcial             | Parcial                 | Broadcasting de eventos |
