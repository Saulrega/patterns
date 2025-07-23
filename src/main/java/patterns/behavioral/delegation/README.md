# Delegation Pattern

El patrón Delegation permite que un objeto pase (delegue) parte de su responsabilidad a otro objeto, permitiendo una **composición flexible del comportamiento** sin herencia directa.

## ¿Por qué es funcional este ejemplo?

- `ImpresoraDelegada` no imprime directamente: delega esa tarea a otra instancia (`ImpresoraCanon`).
- Permite cambiar la impresora concreta sin modificar el código del delegador.
- Reduce el acoplamiento entre clases.

## Cuándo usarlo

- Cuando quieres reutilizar funcionalidades sin herencia.
- Cuando aplicas el principio de composición sobre herencia.
- Cuando necesitas cambiar el comportamiento en tiempo de ejecución.

## Ventajas

- Bajo acoplamiento.
- Alta reutilización.
- Facilita pruebas unitarias (mocking del delegado).

## Desventajas

- Más clases por manejar.
- Posible pérdida de trazabilidad si se abusa de la delegación.

## Comparación

| Enfoque              | Flexibilidad | Reutilización | Herencia involucrada |
|----------------------|--------------|----------------|------------------------|
| Delegation           | ✅           | ✅             | ❌                    |
| Herencia directa     | ❌           | ✅             | ✅                    |
| Composición simple   | ✅           | ✅             | ❌                    |
