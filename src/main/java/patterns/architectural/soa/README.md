# Service-Oriented Architecture (SOA)

SOA es una arquitectura basada en servicios reutilizables que se comunican a través de contratos definidos, típicamente usando protocolos de red.

## ¿Por qué es funcional este ejemplo?

- `Bus`: simula un Service Bus para registrar e invocar servicios.
- `Servicio`: interfaz común para todos los módulos.
- `ClienteService` y `PedidoService`: servicios independientes con lógica separada.

## Cuándo usarlo

- En sistemas distribuidos grandes con múltiples dominios.
- Cuando se quiere desacoplar lógica entre equipos o departamentos.
- Cuando se necesita interoperabilidad entre sistemas (incluso con lenguajes distintos).

## Ventajas

- Reutilización y estandarización.
- Bajo acoplamiento.
- Escalabilidad funcional.

## Desventajas

- Complejidad técnica (especialmente con SOAP, WS-*).
- Sobrecarga si no se define bien el contrato o hay latencia.
- Difícil versionar sin romper clientes.

## Comparación

| Arquitectura | Contrato definido | Independencia | Protocolo común |
|---------------|--------------------|----------------|------------------|
| SOA           | Sí (estricto)      | Alta           | SOAP/HTTP        |
| Microservices | Sí (flexible)      | Muy alta       | HTTP/REST/gRPC   |
| Modular Monolith | Parcial         | Media          | Interno (local)  |
