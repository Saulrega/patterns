# Phaser Pattern

El Phaser Pattern coordina múltiples threads en fases sucesivas de trabajo, permitiendo que los participantes se sincronicen en cada fase.

## ¿Por qué es funcional este ejemplo?

- Usamos `Phaser` para coordinar avance de fases.
- Cada thread llama `arriveAndAwaitAdvance()` para bloquearse hasta que todos los participantes lleguen.
- Phaser gestiona múltiples fases de forma cíclica y flexible.

## Cuándo usarlo

- Algoritmos paralelos por pasos.
- Simulaciones multithread con fases sincronizadas.
- Procesamiento batch donde los participantes pueden cambiar dinámicamente.

## Ventajas

- Más flexible que `CyclicBarrier` y `CountDownLatch`.
- Soporta fases sucesivas sin recrear objetos.
- Permite registrar/deregistrar participantes dinámicamente.

## Desventajas

- Requiere cuidado al manejar errores: threads colgados pueden bloquear a los demás.
- Ligera sobrecarga de gestión interna comparado con barreras simples.

## Comparación

| Técnica            | Fases sucesivas | Dinámico (agregar/remover threads) | Sincroniza grupo |
|------------------|---------------|-----------------------------|----------------|
| Phaser Pattern       | Sí                | Sí                              | Sí              |
| CyclicBarrier          | Sí                | No                              | Sí               |
| CountDownLatch          | No               | No                              | Sí               |
