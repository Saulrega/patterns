# Strategy Pattern

Este patrón permite encapsular algoritmos dentro de objetos que pueden ser intercambiados sin modificar la lógica del objeto principal que los utiliza.

## ¿Por qué es funcional este ejemplo?

- `EstrategiaPago` define una interfaz común para múltiples formas de pago.
- `ProcesadorPago` puede cambiar de estrategia dinámicamente según el contexto.
- El código es flexible, extensible y fácil de mantener.

## Cuándo usarlo

- Cuando múltiples algoritmos hacen lo mismo de diferente manera.
- Cuando necesitas cambiar la lógica en tiempo de ejecución.
- Para evitar condicionales duplicados o switch extensos.

## Ventajas

- Desacopla el algoritmo del objeto que lo usa.
- Fácil de extender con nuevas estrategias sin modificar código existente.
- Fomenta el principio de abierto/cerrado (Open/Closed Principle).

## Desventajas

- Puede agregar complejidad si los algoritmos son simples.
- Requiere crear varias clases pequeñas.

## Comparación

| Enfoque              | Flexibilidad | Escalabilidad | Mantenibilidad |
|----------------------|--------------|----------------|----------------|
| Strategy Pattern     | ✅           | ✅             | ✅             |
| if-else / switch     | ❌           | ❌             | ❌             |
| Herencia directa     | ❌           | ❌             | ❌             |
