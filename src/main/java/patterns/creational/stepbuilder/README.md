# Step Builder Pattern

El patrón Step Builder divide el proceso de construcción en pasos claramente definidos mediante interfaces, forzando al usuario a seguir un flujo específico.

## ¿Por qué es funcional este ejemplo?

- `User.builder()` devuelve una interfaz que guía al usuario paso a paso.
- Cada paso retorna una interfaz del siguiente paso requerido.
- `App` no puede crear un `User` sin completar todos los pasos.

## Cuándo usarlo

- Cuando el orden de los campos importa.
- Cuando hay múltiples campos obligatorios y se quiere prevenir errores de uso.
- En DSLs (Domain Specific Languages) fluídas.

## Ventajas

- Evita errores de construcción.
- Muy legible e intuitivo.
- Se adapta bien a APIs públicas robustas.

## Desventajas

- Muchas interfaces = más código.
- Puede ser overkill para objetos simples.

## Comparación

| Patrón         | Orden forzado | Campos opcionales | Complejidad | Uso típico              |
|----------------|----------------|--------------------|-------------|-------------------------|
| Builder        | No             | Sí                 | Media       | Objetos configurables   |
| Step Builder   | Sí             | No (por diseño)    | Alta        | DSLs, objetos sensibles |
