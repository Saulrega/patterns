# State Pattern

El patrón State permite que un objeto cambie su comportamiento dependiendo de su estado interno, moviendo la lógica a clases que representan cada estado.

## ¿Por qué es funcional este ejemplo?

- `SalaReunion` cambia dinámicamente su comportamiento al delegar en clases de estado como `EstadoDisponible`, `EstadoReservado`, y `EstadoEnUso`.
- Evita condicionales como `if (estado == X)` dentro de la clase principal.

## Cuándo usarlo

- Objetos que cambian comportamiento según su estado.
- Lógica compleja basada en estado que se repite.
- Evitar estructuras rígidas como `switch-case`.

## Ventajas

- Desacopla los estados en clases independientes.
- Mejora la mantenibilidad.
- Facilita agregar nuevos estados sin modificar clases existentes.

## Desventajas

- Puede haber muchas clases pequeñas si hay muchos estados.
- Mayor complejidad inicial para casos simples.

## Comparación

| Enfoque          | Desacoplamiento | Escalabilidad | Legibilidad |
|------------------|------------------|----------------|--------------|
| State Pattern    | ✅               | ✅             | ✅           |
| if-else por estado | ❌             | ❌             | ❌           |
| Enum + switch     | Medio           | ❌             | Medio        |
