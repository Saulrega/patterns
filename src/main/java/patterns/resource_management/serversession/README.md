# Server Session Pattern

El patrón Server Session crea un objeto de sesión en el servidor para cada cliente activo. Mantiene estado y recursos relacionados a ese cliente mientras está conectado.

## ¿Por qué es funcional este ejemplo?

- `ServerSession` mantiene la cola de mensajes y estado de cada cliente.
- El servidor crea y destruye sesiones al conectar/desconectar clientes.
- Se limpia correctamente la sesión y los recursos al finalizar.

## Cuándo usarlo

- En aplicaciones que necesitan mantener contexto de cliente en el servidor (chat, trading, multiplayer).
- Cuando se quiere optimizar recursos asociando datos o buffers por cliente.
- Cuando la comunicación es *stateful*.

## Ventajas

- Permite manejar datos de cliente de forma aislada.
- Facilita el control de recursos por cliente.
- Manejo explícito del ciclo de vida de sesión.

## Desventajas

- Aumenta consumo de memoria en el servidor.
- Puede ser menos escalable que un modelo completamente *stateless*.

## Comparación

| Técnica            | Mantiene estado | Escalable | Uso típico                 |
|--------------------|-----------------|-----------|---------------------------|
| Server Session     | Sí              | Media     | Protocolos stateful, chat |
| Stateless Server    | No             | Alta      | APIs REST, microservicios |
| Connection Pool     | Parcial        | Alta      | Optimizar conexiones DB   |
