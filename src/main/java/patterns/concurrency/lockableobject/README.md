# Lockable Object Pattern

Este patrón encapsula dentro de un objeto la gestión de su propio estado de sincronización, exponiendo métodos para `lock()`, `unlock()` y operaciones seguras.

## ¿Por qué es funcional este ejemplo?

- El objeto administra su propio `ReentrantLock`.
- Otros componentes usan la interfaz pública para coordinar acceso.
- Encapsula sincronización, reduciendo acoplamiento externo.

## Cuándo usarlo

- Recursos compartidos en concurrencia multi-thread.
- Modelos orientados a objetos donde cada objeto maneja su propia consistencia.
- Operaciones que necesitan bloqueo explícito y control fino.

## Ventajas

- Encapsula control de concurrencia en el propio objeto.
- Reduce errores de sincronización externos.
- Patrón claro y mantenible.

## Desventajas

- Potencial de deadlocks si varios objetos lockeables se usan en cascada.
- Necesita coordinación externa si hay dependencias entre múltiples objetos.

## Comparación

| Técnica             | Encapsula sincronización | Expone lock/unlock | Control externo necesario |
|-------------------|-----------------------|--------------------|-------------------|
| Lockable Object      | Sí                      | Sí                    | Parcial             |
| Monitor interno       | Sí                      | No                    | No                  |
| Synchronize externo   | No                      | N/A                  | Sí                   |
