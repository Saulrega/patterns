# Flyweight Pattern

El patrón Flyweight optimiza el uso de memoria compartiendo objetos comunes entre múltiples instancias. Reduce el costo de crear y mantener muchos objetos similares.

## ¿Por qué es funcional este ejemplo?

- `ShapeFactory` reutiliza instancias de `Circle` por color.
- El estado intrínseco (color) se comparte entre múltiples círculos.
- El estado extrínseco (coordenadas, radio) se pasa como parámetros al método `draw`.

## Cuándo usarlo

- Cuando se trabaja con **muchos objetos similares**.
- Cuando se quiere **ahorrar memoria y recursos**.
- Cuando el objeto tiene partes **inmutables** que se pueden compartir.

## Ventajas

- Reduce drásticamente el uso de memoria.
- Mejora performance en escenarios de gran escala.
- Bajo costo de creación de objetos.

## Desventajas

- Mayor complejidad en gestión de estado extrínseco.
- Código menos intuitivo si se abusa.

## Comparación

| Patrón   | Comparte estado | Optimiza memoria | Uso típico               |
|----------|------------------|------------------|-------------------------|
| Flyweight | Sí               | Sí               | Gráficos 2D, editores    |
| Prototype | No               | Parcial          | Clonar objetos complejos |
| Singleton | Sí (1 global)    | Parcial          | Acceso controlado        |
