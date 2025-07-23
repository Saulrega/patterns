# Event Queue Pattern

El Event Queue Pattern usa una cola compartida para **desacoplar** la producción y el consumo de eventos. Productores colocan eventos en la cola y consumidores los procesan cuando están listos.

## ¿Por qué es funcional este ejemplo?

- La cola (`BlockingQueue`) permite sincronizar productores y consumidores.
- Si no hay eventos, el consumidor espera sin consumir CPU.
- Productor y consumidor corren en threads separados y desacoplados.

## Cuándo usarlo

- En procesamiento de eventos en background.
- Como base de sistemas de mensajería.
- En arquitecturas orientadas a eventos.

## Ventajas

- Desacopla completamente productor y consumidor.
- Buffer natural de eventos.
- Escalable y robusto para concurrencia.

## Desventajas

- Requiere cuidado para dimensionar la cola en escenarios de alta carga.
- Si el consumidor es más lento, la cola puede crecer y consumir memoria.

## Comparación

| Técnica             | Desacopla productor/consumidor | Bufferiza | Bloquea consumidor si no hay eventos |
|-------------------|---------------------|------------|---------------------|
| Event Queue          | Sí                       | Sí            | Sí                    |
| Callback directo         | No                      | No            | N/A                  |
| Reactor Pattern         | Sí                       | Sí             | No (no bloqueante)        |
