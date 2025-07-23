# Bridge Pattern

El patrón Bridge separa la abstracción (la interfaz de alto nivel) de su implementación, permitiendo que ambas evolucionen por separado.

## ¿Por qué es funcional este ejemplo?

- `Device` define la interfaz común para implementaciones concretas (`TV`, `Radio`).
- `Remote` actúa como abstracción que opera sobre un `Device`.
- `BasicRemote` extiende la abstracción sin tocar las implementaciones.

## Cuándo usarlo

- Cuando se tiene una jerarquía de clases combinada y se quiere desacoplarla.
- Cuando se necesita cambiar independientemente la interfaz y la implementación.
- Cuando las combinaciones explotan (`RemoteControl + Device` por ejemplo).

## Ventajas

- Evita explosión de clases (ej: no se tiene que hacer TVWithBasicRemote, TVWithAdvancedRemote...).
- Separación total entre interfaz y plataforma.
- Facilita testing y extensión.

## Desventajas

- Puede ser overkill si solo se tiene una implementación.
- Introduce más clases e interfaces.

## Comparación

| Patrón   | Enfocado en | Independencia | Jerarquía separada | Uso típico                      |
|----------|-------------|---------------|---------------------|---------------------------------|
| Adapter  | Compatibilidad | No          | No                  | Integrar APIs incompatibles     |
| Bridge   | Flexibilidad  | Sí           | Sí                  | UIs, renderers, controles       |
