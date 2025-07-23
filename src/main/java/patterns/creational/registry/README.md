# Registry Pattern

El patrón Registry proporciona una manera centralizada de registrar y acceder a objetos usando identificadores (normalmente strings o enums).

## ¿Por qué es funcional este ejemplo?

- `ServiceRegistry` actúa como un repositorio global de servicios.
- `EmailService` y `SMSService` se registran con una clave.
- `App` accede a los servicios sin acoplarse a las clases concretas.

## Cuándo usarlo

- Cuando se necesita una forma centralizada y flexible de acceder a objetos.
- Cuando los objetos se registran dinámicamente (plugins, extensiones).

## Ventajas

- Facilita el desacoplamiento.
- Útil para sistemas plugin-based.
- Permite registro y acceso dinámico.

## Desventajas

- Puede ser un "global escondido", cuidado con el abuso.
- No resuelve dependencias como una DI Container.

## Comparación

| Patrón        | Global | Requiere clave | Acceso dinámico | Uso típico                     |
|---------------|--------|----------------|------------------|--------------------------------|
| Singleton     | Sí     | No             | No               | Instancia global única         |
| Multiton      | Sí     | Sí             | Sí               | Instancia por clave            |
| Registry      | Sí     | Sí             | Sí               | Repositorio central de objetos |
