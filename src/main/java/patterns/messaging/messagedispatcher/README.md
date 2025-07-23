# Message Dispatcher Pattern

El Message Dispatcher Pattern centraliza el enrutamiento de mensajes entrantes hacia los handlers apropiados, desacoplando recepción y procesamiento de mensajes.

## ¿Por qué es funcional este ejemplo?

- Usa `registerHandler` para asociar tipos de mensajes a sus handlers.
- Lógica de enrutamiento está centralizada en el dispatcher.
- Los handlers procesan sólo los mensajes que les corresponden.

## Cuándo usarlo

- Cuando se reciben múltiples tipos de mensajes heterogéneos.
- Cuando se quiere aislar la lógica de enrutamiento del procesamiento de negocio.
- En sistemas basados en eventos, middleware, brokers internos de mensajes.

## Ventajas

- Desacopla componentes y reduce dependencias cruzadas.
- Facilita agregar nuevos tipos de mensajes sin tocar el código existente.
- Centraliza monitoreo y logging de flujo de mensajes.

## Desventajas

- Si no se estructura bien, el dispatcher puede volverse monolítico.
- se necesita manejar cuidadosamente la concurrencia en sistemas multihilo.

## Comparación

| Técnica             | Desacopla productor-consumidor | Enrutamiento centralizado | Uso típico            |
|--------------------|-------------------------|---------------------|----------------------|
| Message Dispatcher    | Sí                     | Sí                   | Procesamiento de eventos |
| Message Channel         | Parcial                  | Parcial                | Canales temáticos de mensajes |
| Direct Calls              | No                     | No                    | Comunicación directa      |
