# Space-Based Architecture

Arquitectura basada en espacios distribuidos de datos para eliminar cuellos de botella y escalar horizontalmente.

## ¿Por qué es funcional este ejemplo?

- `EspacioCompartido`: actúa como data grid compartido.
- `UnidadDeProcesamiento`: nodos que toman tareas del espacio.
- `App`: simula distribución de trabajo entre nodos paralelos.

## Cuándo usarlo

- Aplicaciones con altísimo tráfico (millones de usuarios).
- Cuando los cuellos están en la BD o sincronización de estado.
- Cuando se necesita escalado lineal horizontal.

## Ventajas

- Alta escalabilidad horizontal.
- Tolerancia a fallos si se replica el espacio.
- Buena performance (todo en memoria).

## Desventajas

- Complejidad técnica alta.
- Depende fuertemente del data grid.
- No es común en apps convencionales.

## Comparación

| Arquitectura         | Escalabilidad | Persistencia principal | Ideal para               |
|----------------------|---------------|-------------------------|--------------------------|
| Space-Based          | Altísima      | Grid en memoria         | Alta concurrencia        |
| Microservices        | Alta          | DB por servicio         | Independencia funcional  |
| Monolito             | Baja          | DB central              | Apps simples             |
