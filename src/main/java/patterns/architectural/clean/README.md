# Clean Architecture

Clean Architecture es un enfoque que separa la lógica de negocio de los detalles técnicos (como frameworks o bases de datos), facilitando el mantenimiento, la escalabilidad y los tests.

## ¿Por qué es funcional este ejemplo?

- `Usuario`: Entidad con reglas de dominio.
- `CrearUsuarioUseCase`: Caso de uso con lógica específica.
- `UsuarioRepository`: Interfaz para desacoplar la persistencia.
- `UsuarioRepositoryMemoria`: Implementación concreta de almacenamiento.
- `ConsolaControlador`: Entrada simulada tipo UI.
- `App`: Orquestador que une todo.

## Cuándo usarlo

- En sistemas con lógica de negocio compleja.
- Cuando se necesita alta mantenibilidad y testeabilidad.
- Cuando se quiere aislar la lógica de frameworks.

## Ventajas

- Alta separación de capas.
- Lógica de negocio independiente de detalles externos.
- Fácil de testear.

## Desventajas

- Más complejidad inicial.
- Overhead innecesario para apps muy chicas.

## Comparación

| Arquitectura       | Independencia | Testeabilidad | Curva de aprendizaje |
|--------------------|---------------|----------------|-----------------------|
| Clean Architecture | Muy Alta      | Muy Alta       | Media/Alta            |
| MVC                | Baja          | Media          | Baja                  |
| Layered            | Media         | Media/Alta     | Media                 |
