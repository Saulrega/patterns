# Backpressure Pattern

El Backpressure Pattern controla el ritmo de un flujo de datos para que el consumidor no sea sobrepasado por el productor. En este ejemplo:

- `BlockingQueue` limita la capacidad del buffer.
- Si el consumidor va lento, el productor bloquea en `queue.put()`.
- Esto protege el sistema de sobrecarga y consumo excesivo de memoria.

## Cuándo usarlo

- En procesamiento de streams de datos.
- Cuando productor y consumidor tienen velocidades desbalanceadas.
- En sistemas reactivos y arquitecturas basadas en eventos.

## Ventajas

- Protege recursos (memoria, CPU).
- Mejora estabilidad y resiliencia del sistema.
- Permite desacoplar productor y consumidor de forma segura.

## Desventajas

- Puede introducir latencia por bloqueo.
- Requiere dimensionar adecuadamente los buffers.

## Comparación

| Técnica           | Controla ritmo | Evita saturación | Latencia posible |
|-----------------|--------------|----------------|---------------|
| Backpressure       | Sí               | Sí                  | Sí               |
| Buffer infinito        | No               | No                 | No               |
| Blocking sin límite    | No               | No                 | No               |
