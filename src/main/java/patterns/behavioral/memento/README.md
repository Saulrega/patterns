# Memento Pattern

El patrón Memento permite capturar el estado interno de un objeto (sin romper su encapsulamiento) para poder restaurarlo posteriormente.

## ¿Por qué es funcional este ejemplo?

- `Texto` actúa como el Originator que genera y restaura su propio estado.
- `TextoMemento` encapsula ese estado.
- `Historial` administra una pila de estados anteriores para simular "deshacer".

## Cuándo usarlo

- Implementación de funcionalidades "deshacer"/"rehacer".
- Para guardar snapshots del estado sin violar el encapsulamiento.
- Cuando el estado del objeto cambia con frecuencia y debe ser reversible.

## Ventajas

- Separa el historial del objeto principal.
- No expone los detalles internos del estado.
- Flexible para restauraciones puntuales.

## Desventajas

- Puede consumir mucha memoria si el estado es pesado.
- Requiere cuidado al guardar estados completos con referencias.

## Comparación

| Enfoque       | Encapsulamiento | Facilidad de restauración | Uso de memoria |
|----------------|-------------------|-----------------------------|-----------------|
| Memento Pattern | ✅                | ✅                          | ❌ (puede crecer) |
| Snapshot manual | ❌                | ✅                          | ✅              |
