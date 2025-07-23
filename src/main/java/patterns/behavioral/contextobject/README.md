# Context Object Pattern

Este patrón encapsula información contextual en un único objeto compartido que es utilizado por múltiples componentes, **evitando duplicación de parámetros** y promoviendo un diseño más limpio.

## ¿Por qué es funcional este ejemplo?

- Todos los servicios (`Autenticación`, `Autorización`, `Auditoría`) reciben el mismo `Contexto`.
- La información común (usuario, rol, IP) se mantiene centralizada.
- Se reduce la necesidad de pasar múltiples argumentos repetitivos.

## Cuándo usarlo

- Cuando múltiples servicios necesitan la misma información.
- Cuando quieres reducir la complejidad de llamadas a métodos.
- En sistemas con lógica compartida entre pasos de una transacción.

## Ventajas

- Bajo acoplamiento.
- Menor cantidad de parámetros en métodos.
- Código más limpio y fácil de mantener.

## Desventajas

- Si se usa mal, puede convertirse en un objeto "Dios" que sabe demasiado.
- Puede ocultar dependencias reales si se abusa de él.

## Comparación

| Enfoque               | Centraliza datos | Reduce parámetros | Bajo acoplamiento |
|------------------------|------------------|-------------------|-------------------|
| Context Object         | ✅               | ✅                | ✅                |
| Paso de argumentos     | ❌               | ❌                | ✅ (si está bien definido) |
| Variables globales     | ✅               | ✅                | ❌                |
