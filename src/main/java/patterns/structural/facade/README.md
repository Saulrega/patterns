# Facade Pattern

El patrón Facade provee una interfaz simplificada a un subsistema complejo. Facilita la interacción del cliente sin exponer los detalles internos.

## ¿Por qué es funcional este ejemplo?

- `HomeTheaterFacade` simplifica la interacción con `AudioSystem`, `VideoSystem` y `LightingSystem`.
- El cliente (`App`) solo usa la fachada para controlar todo.

## Cuándo usarlo

- Cuando se quiere encapsular la complejidad de un subsistema.
- Cuando se necesita desacoplar cliente y subsistema.
- Cuando se quiere ofrecer una API más amigable o estable.

## Ventajas

- Reduce el acoplamiento entre cliente y subsistema.
- Facilita el uso de APIs complejas.
- Mejora la mantenibilidad.

## Desventajas

- Puede volverse un “dios” si crece demasiado.
- Puede ocultar funcionalidad avanzada del subsistema.

## Comparación

| Patrón   | Propósito              | Encapsula | Simplifica |
|---------|-----------------------|------------|-------------|
| Facade   | Proveer interfaz simple | Sí         | Sí          |
| Adapter  | Compatibilizar interfaces | Parcial     | Parcial      |
| Proxy    | Controlar acceso        | Parcial     | Parcial      |
