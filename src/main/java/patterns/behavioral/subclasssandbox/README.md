# Subclass Sandbox Pattern

Este patrón ofrece una colección de métodos protegidos reutilizables (sandbox) en una clase base. Las subclases pueden usarlos libremente para implementar su comportamiento, manteniendo una interfaz común.

## ¿Por qué es funcional este ejemplo?

- `DocumentoBase` define métodos auxiliares comunes (`validarContenido`, `firmarDigitalmente`, etc.).
- Cada subclase (`DocumentoPDF`, `DocumentoWord`) organiza el flujo como lo necesite usando esos métodos.
- A diferencia de `Template Method`, aquí **la subclase controla la lógica de flujo**.

## Cuándo usarlo

- Cuando no se puede imponer un orden de ejecución desde la clase base.
- Cuando se desea que las subclases **usen lógica común sin limitarse a un "template" rígido**.
- Para reducir duplicación sin sacrificar flexibilidad.

## Ventajas

- Reutilización de métodos comunes.
- Alta flexibilidad para las subclases.
- Interfaz pública simple y uniforme.

## Desventajas

- El control del flujo recae completamente en la subclase.
- Menos control sobre el proceso de ejecución completo.

## Comparación

| Patrón               | Flujo definido | Reutilización | Flexibilidad Subclase |
|----------------------|----------------|----------------|------------------------|
| Template Method       | ✅             | ✅             | ❌                     |
| Subclass Sandbox      | ❌             | ✅             | ✅                     |
| Herencia + override   | ❌             | ❌             | ✅                     |
