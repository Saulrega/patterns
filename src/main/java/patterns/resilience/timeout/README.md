# Timeout Pattern

El Timeout Pattern define un límite de tiempo para operaciones costosas o llamadas externas, asegurando que el sistema no se bloquee indefinidamente y liberando recursos a tiempo.

## ¿Por qué es funcional este ejemplo?

- `SlowService` simula un servicio lento que tarda 5 segundos en responder.
- `TimeoutExecutor` impone un timeout de 2 segundos.
- Al exceder el límite, se lanza excepción y la operación se cancela.

## Cuándo usarlo

- Al llamar servicios externos o procesos potencialmente lentos.
- En arquitecturas concurrentes donde bloquear hilos puede saturar el sistema.
- Como mecanismo de resiliencia junto a Retry, Fallback, Circuit Breaker.

## Ventajas

- Protege tu sistema de bloqueos y saturación.
- Mejora la experiencia del usuario al proveer respuestas rápidas en escenarios fallidos.
- Facilita implementación de estrategias de fallback.

## Desventajas

- Un timeout muy corto puede descartar respuestas válidas.
- Requiere ajuste fino según la latencia esperada de los recursos externos.

## Comparación

| Técnica        | Cancela ejecución | Libera recursos rápido | Uso típico              |
|----------------|------------------|---------------------|----------------------|
| Timeout          | Sí               | Sí                  | Llamadas externas lentas |
| Retry             | No              | No                  | Fallas transitorias        |
| Circuit Breaker     | Parcial          | Parcial               | Falla de componente externo |
