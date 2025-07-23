# Service Stub Pattern

El Service Stub Pattern reemplaza un servicio real (por ejemplo, servicio externo de pagos) por una implementación falsa y controlada que devuelve datos predecibles para pruebas.

## ¿Por qué es funcional este ejemplo?

- `PaymentServiceStub` simula un servicio de pagos que siempre devuelve éxito.
- `OrderProcessorTest` prueba la lógica de negocio sin depender de servicios reales ni conexiones de red.
- Se puede modificar el stub para simular errores (por ejemplo, devolver `false` para fallos de pago).

## Cuándo usarlo

- En pruebas unitarias de componentes que dependen de servicios externos.
- Cuando se necesita simular condiciones raras o difíciles de reproducir.
- Cuando el servicio real es lento, costoso o inestable.

## Ventajas

- Rápido y confiable: sin dependencias externas.
- Permite pruebas repetibles y consistentes.
- Facilita testing de caminos de error.

## Desventajas

- No testea la integración real con el servicio (ahí se necesita tests de integración reales o mocks más complejos).

## Comparación

| Técnica           | Verifica interacciones | Devuelve datos reales | Uso típico                  |
|------------------|----------------------|--------------------|---------------------------|
| Service Stub      | No                   | No                 | Simular dependencias externas |
| Mock Object       | Sí                   | No                 | Verificar interacciones       |
| Fake              | No                   | Parcial            | Implementación simplificada   |
