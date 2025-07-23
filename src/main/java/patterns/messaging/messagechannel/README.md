# Message Channel Pattern

El patrón Message Channel define canales dedicados por los que los productores y consumidores envían y reciben mensajes, desacoplando componentes y organizando el flujo de datos de forma lógica y mantenible.

## ¿Por qué es funcional este ejemplo?

- Usa un canal para pedidos y otro para notificaciones.
- Los productores y consumidores están desacoplados.
- Cada canal gestiona su propio tipo de mensaje de forma independiente.

## Cuándo usarlo

- Cuando se quiere separar tipos de mensajes por flujo o responsabilidad.
- En sistemas orientados a eventos con múltiples fuentes y consumidores.
- Cuando se necesita escalar procesamiento de ciertas tareas de forma independiente.

## Ventajas

- Desacopla fuertemente productor y consumidor.
- Facilita escalabilidad agregando consumidores en cada canal.
- Organiza lógicamente los flujos de mensajes.

## Desventajas

- Aumenta la complejidad de configuración en sistemas grandes.
- se necesita monitoreo y métricas para gestionar canales efectivamente.

## Comparación

| Técnica         | Soporta múltiples flujos | Aísla tipos de mensaje | Uso típico             |
|----------------|----------------------|--------------------|----------------------|
| Message Channel | Sí                    | Sí                 | Sistemas event-driven   |
| Data Bus         | Parcial                | Parcial            | Plugins, módulos internos |
| Direct Calls      | No                    | No                 | Comunicación directa     |
