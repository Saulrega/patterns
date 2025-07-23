# Semaphore Pattern

El Semaphore Pattern controla el acceso concurrente a recursos limitados a través de un contador de permisos.

## ¿Por qué es funcional este ejemplo?

- Usamos `Semaphore(2)` para permitir máximo 2 threads concurrentes.
- `acquire()` bloquea threads adicionales hasta que haya permisos disponibles.
- `release()` libera el permiso para otro thread.

## Cuándo usarlo

- Controlar concurrencia en acceso a recursos finitos (conexiones, sockets).
- Implementar pools simples de recursos.
- Proteger regiones críticas con concurrencia limitada.

## Ventajas

- Patrón simple y directo.
- Flexible: se puede aumentar o disminuir permisos en runtime si es necesario.
- Buena herramienta para limitar concurrencia global en sistemas.

## Desventajas

- No protege contra condiciones de carrera dentro de la sección crítica (se debe manejar lógica interna).
- Threads pueden quedarse bloqueados indefinidamente si no se libera permiso.

## Comparación

| Técnica            | Limita concurrencia | Bloquea threads | Control granular |
|------------------|------------------|----------------|----------------|
| Semaphore           | Sí                  | Sí                  | Sí                  |
| Lock / synchronized     | No                  | Sí                  | No                  |
| CountDownLatch          | No                  | Sí (hasta cero)     | No                  |
