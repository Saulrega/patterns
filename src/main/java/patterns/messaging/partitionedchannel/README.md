# Partitioned Channel Pattern

El patrón Partitioned Channel divide un canal de mensajes en particiones independientes según una clave, preservando el orden dentro de cada partición y permitiendo procesamiento paralelo entre ellas.

## ¿Por qué es funcional este ejemplo?

- Usa hash de clave (`message.getKey()`) para asignar mensajes a particiones.
- Dentro de cada partición, los mensajes se procesan en orden FIFO.
- Diferentes claves se distribuyen en particiones distintas, maximizando throughput.

## Cuándo usarlo

- Cuando se necesita preservar orden de mensajes por clave (cliente, sesión, cuenta).
- En brokers distribuidos como Kafka, RabbitMQ (con partitioning).
- Cuando balanceás procesamiento sin sacrificar consistencia parcial.

## Ventajas

- Procesamiento paralelo entre particiones.
- Orden garantizado dentro de cada partición.
- Escalabilidad agregando más particiones.

## Desventajas

- Orden global no garantizado entre particiones.
- Puede haber desbalance de carga si algunas claves producen muchos más mensajes que otras.

## Comparación

| Técnica               | Mantiene orden por clave | Procesamiento paralelo | Uso típico             |
|--------------------|--------------------|-------------------|-----------------------|
| Partitioned Channel | Sí                  | Sí                | Kafka, colas particionadas |
| Competing Consumers | No                 | Sí                | Procesamiento indiscriminado |
| Single Queue          | Sí                 | No                 | Procesamiento secuencial     |
