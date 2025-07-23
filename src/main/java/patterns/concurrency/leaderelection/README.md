# Leader Election Pattern

Este patrón permite a un grupo de threads o procesos **elegir un líder único** para coordinar trabajo compartido.

## ¿Por qué es funcional este ejemplo?

- Usamos `AtomicBoolean` para garantizar exclusividad de líder.
- Cada thread compite continuamente para convertirse en líder.
- Si un líder renuncia, otro thread toma el rol.

## Cuándo usarlo

- Coordinación de nodos en sistemas distribuidos.
- Balanceo de carga con un nodo líder coordinador.
- Control de acceso único a recursos críticos.

## Ventajas

- Desacopla responsabilidad de coordinación.
- Soporta cambio de líder ante fallos o renuncias.
- Patrón simple y efectivo en concurrencia.

## Desventajas

- Puede generar contención si muchos nodos compiten.
- En sistemas distribuidos reales se requieren mecanismos robustos de fallo y consenso.

## Comparación

| Técnica            | Garantiza único líder | Manejo fallos automático | Uso principal |
|-------------------|--------------------|---------------------|------------|
| Leader Election       | Sí                   | Parcial                   | Coordinación |
| Mutex Lock              | Sí                   | No                       | Excluir acceso |
| Quorum/Consensus     | Sí                    | Sí                         | Consistencia datos |
