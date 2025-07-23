# Dead Letter Queue Pattern

El patrón Dead Letter Queue aísla mensajes que no pueden procesarse tras múltiples intentos, enviándolos a una cola de fallos para su posterior análisis o re-procesamiento.

## ¿Por qué es funcional este ejemplo?

- Cuando el mensaje contiene "ERROR", se lanza una excepción.
- Ese mensaje se envía a la Dead Letter Queue.
- Los demás mensajes continúan procesándose sin bloquear el flujo.

## Cuándo usarlo

- Cuando se necesita garantizar que los errores no bloqueen el procesamiento general.
- En sistemas críticos de mensajería, microservicios y pipelines de datos.
- Para monitoreo y recuperación de errores de negocio o datos corruptos.

## Ventajas

- Aísla y captura mensajes problemáticos.
- Evita bloqueos y mantiene fluidez del sistema.
- Permite análisis y recuperación de datos fallidos.

## Desventajas

- Introduce complejidad de gestión de la cola de errores.
- Puede crecer indefinidamente si no se limpia o gestiona adecuadamente.

## Comparación

| Técnica          | Maneja fallos automáticamente | Persistencia de mensajes fallidos | Uso típico          |
|----------------|----------------------|------------------------|---------------------|
| Dead Letter Queue | Sí                   | Sí                      | Errores de negocio, datos corruptos |
| Retry Loop         | Parcial             | No                     | Fallos temporales              |
| Ignorar Error        | No                  | No                     | Procesamiento no crítico        |
