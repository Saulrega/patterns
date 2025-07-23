# Active Object Pattern

El Active Object Pattern desacopla la invocación de métodos de su ejecución real. En este ejemplo:

- `ActiveObject` mantiene una cola de tareas (`taskQueue`) y un thread trabajador que las ejecuta.
- El cliente (`App`) llama a `doSomething()`, que solo **encola** la tarea, devolviendo inmediatamente.
- El worker interno toma cada tarea de la cola y la ejecuta en orden.

## Cuándo usarlo

- Cuando se necesita asincronía en la ejecución de métodos públicos.
- Cuando se quiere encapsular concurrencia de forma segura.
- En sistemas donde la secuencia de ejecución de métodos importa.

## Ventajas

- Desacopla invocación y ejecución.
- Oculta la gestión de hilos al cliente.
- Evita la necesidad de sincronización explícita por parte del consumidor.

## Desventajas

- Puede introducir latencia (cola interna).
- Necesita manejo de shutdown y terminación de hilos.

## Comparación

| Técnica            | Asincronía | Encapsula concurrencia | Orden garantizado |
|-------------------|-----------|--------------------|----------------|
| Active Object        | Sí          | Sí                    | Sí              |
| Llamada directa        | No         | No                    | No              |
| Executor Service        | Sí          | Parcial                 | Parcial           |
