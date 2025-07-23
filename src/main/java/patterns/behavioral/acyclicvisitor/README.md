# Acyclic Visitor Pattern

Una variación del patrón Visitor clásico que **evita dependencias cíclicas**. Cada clase a visitar solo conoce a la interfaz `Visitor`, y solo ejecuta `instanceof` contra los visitantes específicos que le interesan.

## ¿Por qué es funcional este ejemplo?

- `TextNode` y `ImageNode` representan nodos de un documento.
- `RenderVisitor` implementa interfaces especializadas para cada tipo de nodo.
- La lógica de renderizado está **separada** del modelo de nodos.

## Cuándo usarlo

- Cuando quieres añadir nuevas operaciones a una jerarquía sin modificarla.
- Cuando quieres evitar acoplamiento entre todas las clases de la jerarquía.
- Cuando la jerarquía de visitantes crece más rápido que la de nodos.

## Ventajas

- Gran flexibilidad para añadir nuevos visitantes.
- Sin acoplamiento cruzado fuerte.
- Evita recompilar toda la jerarquía cuando se añade un nuevo visitante.

## Desventajas

- Mayor cantidad de interfaces.
- Requiere hacer casting dinámico (ej. `instanceof`).
- Puede ser menos eficiente que el Visitor clásico en tiempo de ejecución.

## Comparación

| Patrón               | Acoplamiento | Extensibilidad | Jerarquía cerrada |
|----------------------|--------------|----------------|--------------------|
| Visitor clásico      | Alto         | Solo visitantes | ✅                 |
| Acyclic Visitor      | Bajo         | Nodos y visitantes | ❌             |
