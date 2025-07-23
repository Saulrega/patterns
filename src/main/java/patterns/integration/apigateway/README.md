# Microservices API Gateway Pattern

El patrón API Gateway centraliza el acceso de clientes a microservicios, actuando como punto único de entrada que enruta solicitudes y agrega capacidades transversales como seguridad, logging y composición de respuestas.

## ¿Por qué es funcional este ejemplo?

- El cliente solo interactúa con el `ApiGateway`, no conoce los microservicios detrás.
- El gateway enruta las solicitudes al microservicio correspondiente (`ProductService` o `OrderService`).
- Se simula manejo de rutas desconocidas para ilustrar control de flujo.

## Cuándo usarlo

- En arquitecturas de microservicios para simplificar comunicación con clientes.
- Cuando se necesita agregar políticas de seguridad y monitoreo de forma centralizada.
- Cuando se quiere exponer un punto de entrada uniforme para múltiples APIs internas.

## Ventajas

- Desacopla clientes de arquitectura interna.
- Centraliza lógica transversal como auth, rate limiting, logging.
- Facilita versionado y evolución de APIs internas sin impactar clientes.

## Desventajas

- Puede volverse cuello de botella si no se escala adecuadamente.
- Introduce un punto único de fallo (debe diseñarse con alta disponibilidad).

## Comparación

| Técnica            | Punto único de entrada | Maneja auth/log | Uso típico           |
|-------------------|--------------------|--------------|-------------------|
| API Gateway          | Sí                  | Sí               | Arquitecturas microservicio |
| Direct client call      | No                | No               | Apps pequeñas          |
| BFF (Backend for Frontend) | Parcial          | Parcial            | Apps frontend específicas  |
