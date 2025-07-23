# Fluent Interface Pattern

El patrón Fluent Interface permite **encadenar llamadas a métodos** para crear una sintaxis más natural y expresiva al construir o configurar objetos.

## ¿Por qué es funcional este ejemplo?

- `Pizza` permite encadenar llamadas como `conMasa()`, `conSalsa()` y otras, devolviendo `this`.
- Permite crear objetos complejos de forma limpia y legible.
- No es necesario crear constructores o setters separados.

## Cuándo usarlo

- Para construir objetos con múltiples opciones de configuración.
- Cuando se quiere mejorar la legibilidad del código.
- En DSLs, queries, builders o configuraciones extensibles.

## Ventajas

- Alta legibilidad y expresividad.
- Código más limpio, menos repetitivo.
- Fácil de extender con nuevas opciones.

## Desventajas

- Difícil de depurar si se abusa del chaining.
- Puede ocultar errores de configuración si no se validan correctamente los métodos.

## Comparación

| Enfoque                  | Legibilidad | Flexibilidad | Errores en tiempo de compilación |
|--------------------------|-------------|--------------|----------------------------------|
| Fluent Interface         | ✅          | ✅           | ❌ (requiere validación manual)  |
| Builder clásico          | ✅          | ✅           | ✅                               |
| Constructores anidados   | ❌          | ❌           | ✅                               |
