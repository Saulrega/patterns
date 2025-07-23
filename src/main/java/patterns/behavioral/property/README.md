# Property Pattern

El patrón Property permite almacenar propiedades clave-valor de forma flexible y dinámica, sin necesidad de definir campos específicos en la clase.

## ¿Por qué es funcional este ejemplo?

- Se usa `PropertyContainer` para manejar atributos dinámicos del personaje sin necesidad de cambiar su clase.
- Se pueden agregar, modificar o eliminar propiedades en tiempo de ejecución.

## Cuándo usarlo

- Cuando se necesita flexibilidad para definir propiedades en tiempo de ejecución.
- En entidades genéricas o configuraciones extensibles.
- En juegos, formularios, o sistemas de metadatos.

## Ventajas

- Extensibilidad sin modificar la estructura de clases.
- Facilita la creación de objetos dinámicos o genéricos.
- Útil para representar propiedades no conocidas en tiempo de compilación.

## Desventajas

- No es type-safe: las propiedades son `Object`.
- Mayor riesgo de errores en tiempo de ejecución por claves incorrectas.

## Comparación

| Enfoque               | Dinamismo | Seguridad de tipo | Flexibilidad |
|------------------------|------------|--------------------|---------------|
| Property Pattern        | ✅         | ❌                 | ✅            |
| Campos definidos fijos | ❌         | ✅                 | ❌            |
| Map directo en la clase| ✅         | ❌                 | Medio         |
