# Object Pool Pattern

El patrón Object Pool gestiona un conjunto de objetos reutilizables para evitar el costo de creación y destrucción frecuente de objetos pesados.

## ¿Por qué es funcional este ejemplo?

- `ExpensiveObject` simula un objeto costoso.
- `ObjectPool` administra objetos disponibles y prestados.
- Se reutilizan objetos en lugar de instanciar siempre nuevos.

## Cuándo usarlo

- Cuando la creación de objetos es costosa (tiempo, memoria).
- Cuando el número de instancias activas es limitado.

## Ventajas

- Mejora el rendimiento evitando creación repetida.
- Reduce uso de memoria para objetos pesados.
- Fácil de monitorear y controlar recursos.

## Desventajas

- Requiere lógica para resetear correctamente objetos.
- No siempre es más rápido si los objetos son livianos.

## Comparación

| Patrón        | Reutiliza Instancias | Control de Ciclo de Vida | Uso típico                         |
|---------------|----------------------|---------------------------|------------------------------------|
| Singleton     | No                   | Global                    | Logger, configuración              |
| Multiton      | Por clave            | Medio                     | Cache, recursos por tipo           |
| Object Pool   | Sí                   | Total                     | DB connections, threads, sockets   |
