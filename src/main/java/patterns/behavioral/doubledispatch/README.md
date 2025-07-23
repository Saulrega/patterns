# Double Dispatch Pattern

Este patrón permite ejecutar una lógica diferente según **dos tipos dinámicos** en tiempo de ejecución, usando una doble llamada de métodos (`dispatch`).

## ¿Por qué es funcional este ejemplo?

- `Animal` tiene un método `aceptar` que recibe un `Visitante`.
- `Veterinario` implementa `Visitante` y define cómo actuar según el tipo de `Animal`.
- El resultado depende de **ambos tipos**: el del animal y el del visitante.

## Cuándo usarlo

- Cuando necesitas ejecutar lógica que depende del tipo de dos objetos.
- Cuando tienes jerarquías múltiples que interactúan entre sí (como visitantes y elementos).

## Ventajas

- Polimorfismo limpio sin `instanceof`.
- Escalable al añadir nuevas clases de elementos o visitantes.

## Desventajas

- Mayor número de clases.
- Requiere implementar un método por tipo en la jerarquía.

## Comparación

| Enfoque              | Doble tipo dinámico | Polimorfismo limpio | Escalable |
|----------------------|----------------------|----------------------|-----------|
| Double Dispatch      | ✅                   | ✅                   | ✅        |
| instanceof / if-else | ❌                   | ❌                   | ❌        |
| Single Dispatch      | ❌                   | ✅                   | ✅        |
