# Strangler Pattern

El Strangler Pattern permite reemplazar un sistema legacy de forma incremental, construyendo funcionalidades nuevas alrededor del sistema viejo y desviando tráfico gradualmente.

## ¿Por qué es funcional este ejemplo?

- `ApiFacade` actúa como gateway que decide si usar la API legacy o la nueva.
- Permite migrar de a poco, moviendo rutas y lógicas al nuevo sistema.
- Reduce riesgo y permite entregar valor continuamente.

## Cuándo usarlo

- Cuando se migra un sistema crítico grande.
- Cuando se quiere mantener operación mientras reemplazás funcionalidades.
- Cuando el refactor o la reescritura completa es inviable.

## Ventajas

- Menor riesgo que una reescritura de big bang.
- Entrega continua de valor.
- Permite validar nuevo sistema progresivamente.

## Desventajas

- Complejidad de mantener dos sistemas en paralelo durante la transición.
- Puede generar deuda técnica si la migración se estanca.

## Comparación

| Técnica               | Gradual | Big bang | Bajo riesgo | Entrega continua |
|----------------------|---------|-----------|-------------|-------------------|
| Strangler            | Sí      | No        | Sí          | Sí                |
| Reescritura completa | No      | Sí        | No          | No                |
| Modularización       | Parcial | Parcial   | Parcial     | Parcial           |
