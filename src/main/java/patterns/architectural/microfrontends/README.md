# Micro Frontends (simulado en Java)

Micro Frontends dividen una app web en múltiples fragmentos independientes, cada uno manejado por un equipo distinto. Este ejemplo simula esa separación modular.

## ¿Por qué es funcional este ejemplo?

- `MicroFrontend`: interfaz base para módulos UI.
- `ProductosMF` y `UsuariosMF`: componentes independientes.
- `App`: actúa como shell que enruta y renderiza módulos.

## Cuándo usarlo

- Equipos grandes con responsabilidad por dominio.
- Se desea deploy independiente por sección.
- Quieres usar distintas tecnologías en cada parte de la UI.

## Ventajas

- Escalabilidad de equipos y código.
- Independencia de tecnologías.
- Deploy sin afectar toda la UI.

## Desventajas

- Coordinación técnica más compleja (routing, eventos globales, estilos).
- Tamaño inicial de app mayor si no se optimiza bien.
- Fragmentación en experiencia de usuario si no se diseña cuidadosamente.

## Comparación

| Arquitectura       | Independencia | Deploy por módulo | Tecnologías mixtas |
|--------------------|---------------|--------------------|---------------------|
| Micro Frontends    | Muy alta      | Sí                 | Sí                  |
| SPA modular        | Media         | No                 | No                  |
| Monolito frontend  | Baja          | No                 | No                  |
