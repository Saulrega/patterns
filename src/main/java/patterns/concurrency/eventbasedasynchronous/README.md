# Event-Based Asynchronous Pattern

Este patrón permite emitir eventos de forma asíncrona a múltiples consumidores registrados, desacoplando productor y consumidor.

## ¿Por qué es funcional este ejemplo?

- `AsyncEventSource` gestiona listeners y dispara eventos en un thread separado.
- Listeners procesan eventos sin bloquear el flujo principal.
- Productor y consumidores están completamente desacoplados.

## Cuándo usarlo

- UIs con botones, inputs y handlers.
- Sistemas de mensajería interna en apps de servidor.
- Comunicación asíncrona entre módulos desacoplados.

## Ventajas

- Desacopla componentes.
- Escalable y flexible.
- Soporta múltiples listeners de forma natural.

## Desventajas

- Manejo de errores en listeners debe ser robusto.
- Difícil de trazar en sistemas grandes (se necesita logs o tracing de eventos).

## Comparación

| Técnica             | Asíncrono | Soporta múltiples consumidores | Desacoplado |
|-------------------|---------|-------------------------|------------|
| Event-Based Asynchronous | Sí          | Sí                         | Sí           |
| Llamada directa           | No         | No                       | No            |
| Callback simple           | Sí          | No                        | Parcial       |
