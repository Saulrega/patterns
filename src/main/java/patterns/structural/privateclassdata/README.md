# Private Class Data Pattern

El patrón Private Class Data encapsula datos internos de una clase en un objeto de datos privado, protegiendo su integridad y evitando exposición innecesaria.

## ¿Por qué es funcional este ejemplo?

- `Engine` solo interactúa con `EngineData` para leer valores internos.
- Los datos no se exponen ni son modificables desde fuera de `Engine`.
- Permite modificar internamente cómo se almacenan o acceden los datos sin afectar a los clientes de la API pública.

## Cuándo usarlo

- Cuando se quiere reforzar encapsulamiento de datos internos.
- Cuando se busca separar claramente datos de comportamiento.
- Cuando se necesita preparar tu clase para cambios futuros en la estructura de datos.

## Ventajas

- Mayor seguridad de datos internos.
- Facilita mantenimiento y refactorización.
- Mejora cohesión de comportamiento vs datos.

## Desventajas

- Puede agregar boilerplate innecesario en objetos muy simples.
- La encapsulación excesiva a veces complica el código.

## Comparación

| Técnica           | Protege datos internos | Mejora encapsulación | Introduce clase extra | Uso típico               |
|-------------------|-----------------------|----------------------|----------------------|--------------------------|
| Private Class Data | Sí                   | Alta                  | Sí                   | Librerías, frameworks     |
| Campos privados normales | Parcial        | Media                | No                   | Clases simples            |
| DTO plano           | No                  | Baja                  | Sí                   | Transporte de datos      |
