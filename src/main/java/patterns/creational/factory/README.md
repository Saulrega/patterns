# Factory Method Pattern

Este patrón define una interfaz para crear un objeto, pero deja que las subclases decidan qué clase instanciar. Permite que una clase delegue la creación de objetos a sus subclases.

## ¿Por qué es funcional este ejemplo?

- `Transport` es la interfaz común.
- `Truck` y `Ship` son implementaciones concretas.
- `Logistics` define el método `planDelivery`, que usa un `createTransport` abstracto.
- `RoadLogistics` y `SeaLogistics` implementan `createTransport` devolviendo diferentes transportes.

## Cuándo usarlo

- Cuando una clase no puede anticipar qué subclase de objetos debe crear.
- Cuando se quiere delegar la responsabilidad de instanciación.

## Ventajas

- Desacopla la lógica de uso de objetos de su creación.
- Facilita la extensión para nuevas clases concretas.

## Desventajas

- Aumenta la cantidad de clases en el sistema.
- Puede ser overkill si solo hay una clase concreta.

## Comparación

| Patrón            | Complejidad | Flexibilidad | Uso típico                     |
|-------------------|-------------|--------------|--------------------------------|
| Factory Method    | Baja        | Media        | Decidir una instancia específica |
| Abstract Factory  | Media       | Alta         | Crear familias de productos    |
| Builder           | Media       | Alta         | Objetos complejos paso a paso  |
