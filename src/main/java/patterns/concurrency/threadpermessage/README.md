# Thread-Per-Message Pattern

Este patrón asigna un thread a cada mensaje entrante, procesando en paralelo cada solicitud sin compartir estado.

## ¿Por qué es funcional este ejemplo?

- Cada mensaje dispara un thread que maneja su ciclo de vida.
- Evita complejidad de sincronización entre tareas.
- Patrón muy simple de implementar y entender.

## Cuándo usarlo

- Sistemas con baja carga de solicitudes.
- Prototipos o pruebas concurrentes.
- Escenarios donde la simplicidad importa más que la eficiencia extrema.

## Ventajas

- Código simple y claro.
- Independencia total entre threads: bajo riesgo de condiciones de carrera.
- Manejo natural de concurrencia.

## Desventajas

- No escala bien en sistemas de alta carga: crear/desechar threads es costoso.
- Riesgo de agotar recursos de sistema (threads) si la llegada de mensajes es muy alta.

## Comparación

| Técnica               | Crea thread por mensaje | Control de concurrencia | Escalabilidad |
|---------------------|-------------------|----------------------|------------|
| Thread-Per-Message      | Sí                     | Simple                       | Baja         |
| Thread Pool               | No                     | Moderado                     | Alta           |
| Reactor Pattern            | No                     | Avanzado                    | Muy alta      |
