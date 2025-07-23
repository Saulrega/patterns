# Update Method Pattern

Este patrón define un método `update()` en los objetos que necesitan ser actualizados regularmente durante un ciclo de ejecución, como en juegos o simulaciones.

## ¿Por qué es funcional este ejemplo?

- Cada entidad (`Jugador`, `Enemigo`) implementa su propia lógica de actualización.
- El ciclo de juego (`Juego`) llama a `update()` en cada frame a cada entidad registrada.
- Se evita una clase central con lógica compleja para manejar múltiples tipos.

## Cuándo usarlo

- En motores de juegos, animaciones o simulaciones.
- Cuando necesitas actualizar múltiples objetos de forma consistente.
- Si buscas flexibilidad por entidad.

## Ventajas

- Permite lógica específica por objeto.
- Escalable: puedes agregar más entidades fácilmente.
- Desacopla la lógica de actualización del motor principal.

## Desventajas

- Puede causar problemas de rendimiento si no se gestiona bien en tiempo real.
- Difícil de depurar si muchos objetos tienen lógica compleja.

## Comparación

| Enfoque              | Flexibilidad | Acoplamiento | Rendimiento |
|----------------------|--------------|--------------|-------------|
| Update Method        | ✅           | Bajo         | Alto (si bien usado) |
| Lógica centralizada  | ❌           | Alto         | Medio       |
