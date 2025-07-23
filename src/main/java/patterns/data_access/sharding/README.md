# Sharding Design Pattern

Este patrón distribuye grandes volúmenes de datos entre múltiples bases de datos ("shards"), según una clave de partición, para escalar horizontalmente.

## ¿Por qué es funcional este ejemplo?

- Cada `Shard` simula una base de datos separada.
- `ShardManager` determina el destino de cada cliente usando `id % númeroDeShards`.
- Se logra escalabilidad y distribución de carga sin depender de una única base de datos.

## Cuándo usarlo

- Cuando tu aplicación escala más allá de lo que una sola base puede manejar.
- Cuando necesitas alta disponibilidad, partición y rendimiento.
- Ideal en arquitecturas distribuidas y multicliente.

## Ventajas

- Alta escalabilidad y distribución de carga.
- Mejora de rendimiento al reducir cuellos de botella.

## Desventajas

- Aumenta la complejidad del enrutamiento de datos.
- Consultas cruzadas entre shards son más difíciles.
- Transacciones ACID distribuidas son complejas.

## Estrategias comunes de sharding

- Por rango (ej: IDs de 1–1000 en shard A, 1001–2000 en B)
- Por hash (como este ejemplo: `id % N`)
- Por geografía, cliente, u organización
