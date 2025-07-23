# Microservices Client-Side UI Composition

Este patrón aplica el enfoque de microservicios también en el frontend, donde cada sección de la interfaz está a cargo de un micro frontend que consume su propio microservicio.

## ¿Por qué es funcional este ejemplo?

- `UserService` y `OrderService` simulan microservicios backend.
- `UserComponent` y `OrdersComponent` renderizan secciones de UI.
- `DashboardUI` actúa como host y las compone.
- Cada componente es independiente, autónomo y reemplazable.

## Cuándo usarlo

- En aplicaciones grandes con múltiples equipos trabajando en features separados.
- Cuando se quiere escalar el frontend horizontalmente (como backend).
- Cuando el deployment independiente es clave.

## Ventajas

- Separación por dominio funcional.
- Equipos trabajan de forma independiente.
- Componentes fácilmente reemplazables o desplegables por separado.

## Desventajas

- Puede haber problemas de integración (estilos, estado compartido).
- Comunicación entre componentes puede volverse compleja.
- Necesita tooling (Single-SPA, Module Federation, etc.) si es real.

## Comparación

| Patrón                       | Autonomía | Escalabilidad | Composición dinámica |
|-----------------------------|-----------|----------------|------------------------|
| Client-Side UI Composition  | Alta      | Muy Alta       | Sí                     |
| Monolítico SPA              | Baja      | Media          | No                     |
| BFF (Backend for Frontend)  | Alta      | Alta           | Parcial                |
