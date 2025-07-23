# Routing Slip Pattern

El Routing Slip Pattern adjunta una lista de pasos al mensaje. Cada componente lee el próximo paso y pasa el mensaje al siguiente destino, construyendo un flujo de procesamiento dinámico y flexible.

## ¿Por qué es funcional este ejemplo?

- El mensaje contiene su propio "routing slip" con pasos: validar, transformar, guardar.
- Cada procesador ejecuta su parte y pasa el mensaje al siguiente.
- El flujo se define en tiempo de ejecución, no en código estático.

## Cuándo usarlo

- Cuando se necesita pipelines de procesamiento dinámicos.
- En ESB y sistemas de integración donde el flujo depende del mensaje.
- Cuando se quiere desacoplar el flujo de la orquestación central.

## Ventajas

- Máxima flexibilidad en el flujo de procesamiento.
- Facilita extensibilidad sin cambiar lógica del router.
- Encapsula el flujo junto al mensaje.

## Desventajas

- Puede complicar el debugging en sistemas grandes.
- Necesita asegurar que todos los procesadores estén correctamente registrados.

## Comparación

| Técnica         | Flujo dinámico | Requiere orquestador | Uso típico             |
|----------------|--------------|----------------|----------------------|
| Routing Slip      | Sí              | No               | Pipelines dinámicos     |
| Orquestador central | No             | Sí               | Workflows estáticos     |
| Chain of Responsibility | Parcial     | No               | Procesamiento secuencial flexible |
