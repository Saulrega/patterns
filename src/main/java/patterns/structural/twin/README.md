# Twin Pattern

El Twin Pattern divide responsabilidades de un objeto en **dos clases gemelas**, que colaboran mediante referencias mutuas. Es una forma de simular herencia múltiple combinando comportamientos complementarios.

## ¿Por qué es funcional este ejemplo?

- `GameEntity` maneja lógica de movimiento y estado interno.
- `EntityGraphics` maneja presentación y renderizado.
- Ambas clases tienen referencias mutuas y colaboran directamente.

## Cuándo usarlo

- Cuando se quiere combinar comportamientos sin herencia múltiple.
- Cuando se necesita separar aspectos (por ejemplo, estado vs presentación) de manera limpia pero coordinada.
- Cuando se contruyen arquitecturas ricas en UI/Simulación donde cada parte necesita visibilidad mutua.

## Ventajas

- Simula herencia múltiple en lenguajes que no la soportan.
- Alta cohesión dentro de cada aspecto.
- Facilita testing y separación de responsabilidades.

## Desventajas

- Genera dependencias cíclicas explícitas.
- Puede complicar gestión de ciclo de vida de objetos.

## Comparación

| Patrón           | Simula herencia múltiple | Relación cíclica | Uso típico              |
|------------------|-------------------------|------------------|------------------------|
| Twin             | Sí                      | Sí               | Juegos, UI compleja    |
| Decorator        | No                      | No               | Añadir comportamiento  |
| Bridge           | Parcial                | No               | Separar abstracción e implementación |
