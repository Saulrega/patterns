# Data Bus Pattern

El Data Bus Pattern usa un bus de datos centralizado donde los componentes pueden publicar y recibir mensajes de manera desacoplada, facilitando la extensión y mantenimiento del sistema.

## ¿Por qué es funcional este ejemplo?

- Los componentes no se conocen entre sí: publican/reciben mensajes en el bus.
- Agregar o quitar suscriptores no afecta el emisor.
- Permite lógica de logging, alarmas, u otras acciones de forma plug-and-play.

## Cuándo usarlo

- Cuando se necesita compartir eventos o datos entre módulos sin acoplarlos.
- En sistemas con potencial de crecimiento donde se puede agregar consumidores de datos nuevos.
- En frameworks de UI, juegos, sistemas de plugin/extensión.

## Ventajas

- Reduce acoplamiento entre componentes.
- Facilita pruebas y extensión del sistema.
- Centraliza la lógica de distribución de datos.

## Desventajas

- Puede volverse difícil de rastrear en sistemas muy grandes (debugging de flujo de datos).
- Si no se gestiona bien, puede ser punto único de falla o cuello de botella.

## Comparación

| Técnica         | Desacopla emisor-receptor | Flujo controlado | Uso típico               |
|----------------|--------------------|-----------------|----------------------|
| Data Bus         | Sí                 | No               | Eventos dentro de procesos |
| Message Queue     | Sí                | Sí               | Distribución de trabajo   |
| Direct Calls       | No               | Sí               | Comunicación punto a punto |
