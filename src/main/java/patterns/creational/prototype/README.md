# Prototype Pattern

El patrón Prototype permite crear nuevos objetos clonando una instancia existente, en lugar de instanciarla desde cero.

## ¿Por qué es funcional este ejemplo?

- `Shape` es la clase base con soporte para `clone`.
- `Circle` y `Rectangle` extienden y personalizan.
- `App` demuestra cómo se puede clonar sin acoplarse a los constructores.

## Cuándo usarlo

- Cuando crear un objeto es costoso.
- Cuando se necesita muchas instancias similares.
- Cuando se quiere copiar objetos con su configuración base.

## Ventajas

- Mejora la performance si el constructor es pesado.
- No acopla al código a clases concretas.
- Se pueden almacenar prototipos para clonarlos dinámicamente.

## Desventajas

- Clonar objetos complejos puede ser tricky (deep copy vs shallow).
- El uso de `Cloneable` en Java es limitado y algo anticuado.

## Comparación

| Patrón        | Instancia directa | Clonación | Uso típico                        |
|---------------|--------------------|-----------|-----------------------------------|
| Builder       | Paso a paso        | No        | Objetos complejos configurables   |
| Prototype     | No                 | Sí        | Copias rápidas y configuradas     |
| Factory Method| Sí                 | No        | Instancias nuevas con lógica      |
