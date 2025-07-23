# Spatial Partition Pattern

El patrón Spatial Partition divide el espacio en regiones para organizar objetos, reduciendo el costo de búsquedas espaciales como detección de colisiones o consultas de proximidad.

## ¿Por qué es funcional este ejemplo?

- `SpatialGrid` agrupa objetos en celdas de tamaño fijo.
- Al buscar vecinos, solo se consultan objetos en la misma celda (en lugar de todo el escenario).
- Reduce complejidad de O(n²) a O(k) en promedio para escenarios grandes.

## Cuándo usarlo

- En motores de juego para detectar colisiones o renderizar objetos cercanos.
- En simulaciones físicas.
- En sistemas donde se trabaja con gran cantidad de objetos distribuidos en el espacio.

## Ventajas

- Escala muy bien con muchos objetos.
- Sencillo de implementar.
- Facilita operaciones espaciales rápidas.

## Desventajas

- Si la distribución de objetos es desigual, algunas celdas pueden saturarse.
- Requiere tunear tamaño de celda según escenario.

## Comparación

| Técnica        | Estructura      | Optimiza búsqueda | Escenario típico       |
|--------------|----------------|-------------------|-----------------------|
| Grid         | Plano regular   | Sí               | Topologías uniformes   |
| QuadTree     | Jerárquico      | Sí               | Espacios dispersos     |
| Lista simple | Ninguna         | No               | Escenarios pequeños     |
