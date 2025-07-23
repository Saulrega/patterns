# Double-Checked Locking Pattern

Este patrón asegura inicialización perezosa y segura de objetos en entornos multithread, minimizando overhead de sincronización.

## ¿Por qué es funcional este ejemplo?

- El primer `if` evita bloqueo innecesario.
- El segundo `if` dentro del `synchronized` asegura exclusión mutua en inicialización.
- Usamos `volatile` para garantizar visibilidad de memoria y construcción segura.

## Cuándo usarlo

- Inicialización perezosa de singletons o recursos costosos.
- Cuando se quiere evitar bloqueo en cada acceso tras la inicialización.
- En sistemas multithread donde la consistencia de objetos compartidos es crítica.

## Ventajas

- Reduce costo de sincronización.
- Patrón robusto y probado para entornos concurrentes.
- Código relativamente simple y entendible.

## Desventajas

- En Java previo a Java 5, `volatile` no garantizaba comportamiento correcto (no usar en versiones antiguas).
- En inicializaciones muy rápidas/simple, un patrón eager podría ser suficiente.

## Comparación

| Técnica             | Inicialización perezosa | Thread-safe | Sin bloqueo tras inicialización |
|-------------------|---------------------|------------|----------------------|
| Double-Checked Locking | Sí                    | Sí            | Sí                       |
| Bloque sincronizado    | Sí                    | Sí            | No                       |
| Eager Singleton         | No                    | Sí            | Sí                       |
