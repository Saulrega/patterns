# Lazy Loading Pattern

El patrón Lazy Loading retrasa la creación o carga de objetos costosos hasta el momento en que se necesitan, mejorando tiempos de arranque y consumo de recursos.

## ¿Por qué es funcional este ejemplo?

- `HeavyResource` no se carga hasta que se invoca `operation()`.
- Ahorra tiempo y recursos si el objeto nunca se usa.
- Subsecuentes usos del recurso son instantáneos.

## Cuándo usarlo

- Cuando la inicialización del objeto es costosa o consume muchos recursos.
- Cuando no se sabe si un objeto va a ser usado en cada ejecución.
- Cuando se quiere optimizar tiempos de carga inicial de la aplicación.

## Ventajas

- Mejora performance percibida.
- Reduce consumo de memoria innecesaria.
- Encapsula la lógica de carga diferida en un solo lugar.

## Desventajas

- Si el acceso es concurrente, se debe manejar sincronización correctamente.
- El primer uso puede causar latencia inesperada.

## Comparación

| Técnica        | Inicialización diferida | Sincronización necesaria | Uso típico                  |
|----------------|----------------------|--------------------|---------------------------|
| Lazy Loading     | Sí                 | A veces             | Carga de recursos pesados |
| Eager Loading     | No               | No                 | Objetos siempre requeridos |
| Memoization       | Sí               | Parcial             | Cache de valores de función  |
