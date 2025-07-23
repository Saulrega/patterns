# Scheduler Pattern

El Scheduler Pattern permite planificar la ejecución de tareas futuras o periódicas en sistemas concurrentes.

## ¿Por qué es funcional este ejemplo?

- Usamos `ScheduledExecutorService` para lanzar tareas periódicas y diferidas.
- Las tareas se ejecutan en segundo plano, sin bloquear el hilo principal.
- Controlamos shutdown limpio del scheduler.

## Cuándo usarlo

- Polling o chequeo periódico de estado.
- Reintentos o timeouts de operaciones.
- Limpieza periódica de recursos o caches.

## Ventajas

- Simple de implementar en Java.
- Pool de threads gestionado automáticamente.
- Soporte nativo para tareas periódicas y programadas.

## Desventajas

- Si la tarea periódica tarda más que el intervalo, pueden acumularse ejecuciones (ojo con `scheduleAtFixedRate()` vs `scheduleWithFixedDelay()`).
- Manejo manual de shutdown y errores internos.

## Comparación

| Técnica               | Tareas periódicas | Tareas diferidas | Pool gestionado |
|---------------------|-----------------|------------------|-----------------|
| Scheduler Pattern       | Sí                 | Sí                 | Sí                |
| Thread.sleep() loop        | Parcial              | Parcial             | No                |
| Framework de Scheduling   | Sí                  | Sí                  | Sí (más completo)  |
