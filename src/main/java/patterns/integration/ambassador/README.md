# Ambassador Pattern

El Ambassador Pattern crea un componente intermediario (el embajador) que maneja la comunicación con un servicio remoto, encapsulando lógica de retry, timeout y fallback sin contaminar la lógica de negocio.

## ¿Por qué es funcional este ejemplo?

- El `RemoteServiceAmbassador` maneja retry, timeout y logging.
- La `BusinessService` solo invoca al ambassador y no sabe nada de la infraestructura de red.
- se puede cambiar la lógica de comunicación sin tocar la capa de negocio.

## Cuándo usarlo

- Cuando se llaman a servicios remotos que pueden fallar o ser lentos.
- Cuando se necesita agregar lógica de resiliencia transversal.
- En microservicios que dependen de APIs externas.

## Ventajas

- Aísla la lógica de red de la lógica de negocio.
- Facilita pruebas y mantenimiento.
- Permite extender (logging, tracing, métricas) sin romper la capa de negocio.

## Desventajas

- Introduce una capa adicional de abstracción.
- Puede duplicar lógica si no se centraliza correctamente.

## Comparación

| Técnica            | Maneja fallas | Desacopla negocio-red | Uso típico              |
|-------------------|-------------|---------------------|---------------------|
| Ambassador           | Sí             | Sí                  | Llamadas a servicios remotos |
| Llamada directa        | No             | No                  | Apps simples              |
| Gateway               | Parcial         | Parcial             | Integración de APIs externas |
