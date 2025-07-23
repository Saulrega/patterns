# Hexagonal Architecture (Ports & Adapters)

Hexagonal Architecture promueve un núcleo desacoplado del mundo exterior, conectado por interfaces llamadas **puertos** e implementadas por **adaptadores**.

## ¿Por qué es funcional este ejemplo?

- `TaskService`: lógica de negocio pura.
- `TaskUseCase`: puerto de entrada (definido en el dominio).
- `TaskRepository`: puerto de salida (también en el dominio).
- `ConsoleAdapter`: adaptador de entrada (simula UI o CLI).
- `InMemoryTaskRepository`: adaptador de salida (simula persistencia).

## Cuándo usarlo

- Cuando se quiere que el dominio no dependa de frameworks ni tecnología externa.
- En sistemas con múltiples fuentes de entrada (API, CLI, UI, etc).
- Para facilitar testing, mantenimiento y flexibilidad.

## Ventajas

- Se aisla completamente la lógica del dominio.
- Fácil de testear con mocks.
- Se puede cambiar la UI o la base sin tocar el core.

## Desventajas

- Mayor esfuerzo inicial.
- Si no se entiende bien, puede volverse burocrático o sobreactuado.

## Comparación

| Arquitectura         | Independencia del core | Testeabilidad | Complejidad |
|----------------------|------------------------|----------------|-------------|
| Hexagonal            | Muy Alta               | Muy Alta       | Media/Alta  |
| Clean Architecture   | Alta                   | Alta           | Media       |
| Layered Architecture | Media                  | Media          | Baja        |
