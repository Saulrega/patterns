# Entity-Control-Boundary (ECB) Pattern

Un patrón que divide la lógica de un caso de uso en entidades de dominio, controles de aplicación y fronteras de interfaz.

## ¿Por qué es funcional este ejemplo?

- `ClienteEntity`: encapsula reglas de negocio.
- `ClienteControl`: coordina la lógica del caso de uso.
- `ClienteBoundary`: interfaz para UI (simulada en consola).

## Cuándo usarlo

- En apps con lógica de negocio clara por casos de uso.
- Cuando se busca alta separación de responsabilidades.
- Como base para migrar a Clean Architecture.

## Ventajas

- Claro desacople de responsabilidades.
- Facilita testing por componente.
- Excelente como base para arquitecturas limpias.

## Desventajas

- Inicialmente más verbose.
- No tan popular como MVC/MVP/MVVM en frameworks modernos.

## Comparación

| Patrón | Lógica de caso de uso | Validación de dominio | Interfaz desacoplada |
|--------|------------------------|------------------------|------------------------|
| ECB    | En Control             | En Entity              | En Boundary            |
| MVC    | En Controller          | En Model               | En View                |
| Clean Architecture | Application Layer | Domain Layer       | Interface Adapters     |
