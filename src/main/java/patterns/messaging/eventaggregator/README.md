# Event Aggregator Pattern

El Event Aggregator Pattern centraliza el manejo de eventos en un solo componente, recolectando eventos de múltiples productores y distribuyéndolos a múltiples consumidores sin acoplarlos directamente.

## ¿Por qué es funcional este ejemplo?

- Los componentes publican sus eventos en el agregador sin saber quién los escucha.
- Los listeners se registran en el agregador y reciben eventos de forma desacoplada.
- Facilita extensión y mantenimiento del flujo de eventos.

## Cuándo usarlo

- En aplicaciones UI complejas con muchos componentes que generan eventos.
- En sistemas donde se quiere evitar dependencias directas entre productor y consumidor de eventos.
- Cuando se necesita un punto central para logging, auditoría o monitoreo de eventos.

## Ventajas

- Reduce acoplamiento y dependencias cruzadas.
- Mejora la mantenibilidad y extensibilidad.
- Permite agregar/remover listeners dinámicamente.

## Desventajas

- Puede ser un punto único de falla si no se maneja bien.
- Si crece demasiado, puede volverse difícil de testear y mantener.

## Comparación

| Técnica             | Desacopla productor-consumidor | Centraliza eventos | Uso típico          |
|--------------------|------------------------|----------------|--------------------|
| Event Aggregator     | Sí                   | Sí              | UI complejas, apps modulares |
| Message Bus            | Sí                  | Parcial          | Microservicios, sistemas distribuidos |
| Direct Listeners         | No                 | No               | Componentes pequeños o simples |
