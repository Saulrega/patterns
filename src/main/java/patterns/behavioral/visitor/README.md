# Visitor Pattern

Este patrón permite agregar nuevas operaciones a objetos existentes sin modificar sus clases. Separa el algoritmo (Visitor) de la estructura (Elementos).

## ¿Por qué es funcional este ejemplo?

- Las clases `Producto` y `Servicio` aceptan visitantes externos.
- Las operaciones como `CalculadoraImpuestos` y `GeneradorPDF` están desacopladas del modelo.
- Se pueden agregar nuevos "visitantes" sin modificar las clases de elementos.

## Cuándo usarlo

- Cuando tienes una estructura de objetos estable pero necesitas agregar múltiples operaciones.
- Cuando deseas mantener las responsabilidades separadas.

## Ventajas

- Fácil de extender nuevas operaciones.
- Evita modificar estructuras existentes.
- Sigue el principio de abierto/cerrado.

## Desventajas

- Añadir nuevas clases concretas **requiere modificar el Visitor**.
- Puede ser excesivo para estructuras simples.

## Comparación

| Enfoque              | Nuevas operaciones | Nuevos tipos de objeto | Acoplamiento |
|----------------------|--------------------|--------------------------|--------------|
| Visitor Pattern      | ✅                 | ❌ (más difícil)         | Bajo         |
| if-else dinámico     | ❌                 | ✅                       | Alto         |
