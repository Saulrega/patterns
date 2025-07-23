# Exceptional Case Pattern

El patrón Exceptional Case separa el flujo normal de negocio de la gestión de errores o casos anómalos, usando excepciones para lidiar con condiciones raras.

## ¿Por qué es funcional este ejemplo?

- El método `getUserById` asume la existencia del usuario y lanza excepción si no está.
- La lógica de negocio se mantiene limpia, sin if innecesarios.
- El manejo de casos excepcionales se realiza en un bloque try-catch separado.

## Cuándo usarlo

- Cuando los casos de error no forman parte de la lógica normal de negocio.
- Cuando se quiere simplificar y aclarar el flujo principal de tu código.
- Cuando las condiciones de error realmente son **excepcionales**.

## Ventajas

- Código más legible y limpio.
- Flujo de control explícito para situaciones anómalas.
- Facilita mantenimiento y pruebas.

## Desventajas

- Abusar de excepciones para control de flujo normal **no es buena práctica**.
- Puede complicar rendimiento si las excepciones ocurren muy seguido (por eso deben ser verdaderamente raras).

## Comparación

| Técnica              | Limpia flujo feliz | Maneja errores | Uso típico              |
|---------------------|-------------------|----------------|-----------------------|
| Exceptional Case    | Sí                | Sí (con try/catch) | Validaciones, entidades faltantes |
| Result Wrapper      | Parcial           | Sí (con objeto) | Funcional (Optional)   |
| Código imperativo con if | No             | Sí             | Lógica procedural simple |
