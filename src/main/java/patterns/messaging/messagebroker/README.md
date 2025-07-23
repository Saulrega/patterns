# Message Broker Pattern

El Message Broker Pattern introduce un componente intermediario (broker) que recibe, almacena y distribuye mensajes entre productores y consumidores de forma desacoplada.

## ¿Por qué es funcional este ejemplo?

- El broker actúa como intermediario, desacoplando productor y consumidor.
- Los mensajes se almacenan en el broker hasta ser consumidos.
- La lógica de enrutamiento y almacenamiento está centralizada.

## Cuándo usarlo

- Cuando se necesita persistencia de mensajes y resiliencia ante caídas de componentes.
- En arquitecturas distribuidas y microservicios.
- Cuando se quiere escalar productores y consumidores independientemente.

## Ventajas

- Desacopla completamente productores y consumidores.
- Provee almacenamiento y durabilidad de mensajes.
- Facilita enrutamiento complejo y patrones como pub/sub, colas de trabajo, etc.

## Desventajas

- Introduce un nuevo punto de infraestructura a administrar.
- Puede convertirse en cuello de botella si no se escala correctamente.

## Comparación

| Técnica           | Persiste mensajes | Enrutamiento flexible | Uso típico             |
|------------------|----------------|--------------------|----------------------|
| Message Broker     | Sí             | Sí                  | Microservicios, sistemas distribuidos |
| Message Dispatcher    | No             | Parcial              | Sistemas internos, apps embebidas   |
| Direct Calls          | No             | No                  | Apps simples, monolitos pequeños   |
