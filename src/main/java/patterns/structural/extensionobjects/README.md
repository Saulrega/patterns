# Extension Objects Pattern

El patrón Extension Objects permite agregar comportamientos a objetos existentes de forma dinámica, usando interfaces y una estructura de extensión.

## ¿Por qué es funcional este ejemplo?

- `Human` extiende `Entity`, que puede almacenar extensiones.
- `GreeterExtension` define una funcionalidad opcional.
- `App` demuestra cómo se agrega y usa una extensión en tiempo de ejecución.

## Cuándo usarlo

- Cuando se quiere agregar funcionalidades sin modificar el objeto original.
- Cuando se necesita evitar herencia múltiple.
- Cuando se implementa un sistema plugin-like.

## Ventajas

- Altamente extensible sin modificar código existente.
- Evita herencia y acoplamiento fuerte.
- Se adapta a comportamientos opcionales.

## Desventajas

- Puede ser más complejo de seguir.
- Requiere casting si no usas genéricos bien.

## Comparación

| Patrón              | Extensible | Dinámico | Usa interfaces | Uso típico                    |
|---------------------|------------|----------|----------------|-------------------------------|
| Extension Objects   | Sí         | Sí       | Sí             | Plugins, capacidades opcionales|
| Decorator           | Sí         | Sí       | Sí             | Añadir comportamiento         |
| Strategy            | Parcial    | Sí       | Sí             | Intercambio de comportamiento |
