# Multiton Pattern

Multiton es una variación del Singleton que mantiene una única instancia por cada clave específica. Útil para contextos donde hay un conjunto limitado de objetos globales controlados.

## ¿Por qué es funcional este ejemplo?

- `ThemeFactory` mantiene una instancia única de `Theme` por cada `ThemeType`.
- `getTheme` devuelve siempre la misma instancia para cada tipo.
- `App` demuestra que se reutilizan los objetos por clave.

## Cuándo usarlo

- Cuando se necesita una instancia única por categoría o tipo.
- Útil en gestión de conexiones, configuraciones por entorno, temas de UI, etc.

## Ventajas

- Control sobre la cantidad de instancias.
- Reutilización eficiente de objetos.
- Encapsula la lógica de instanciación y acceso.

## Desventajas

- Es una forma de estado global: puede dificultar testeo si se abusa.
- Puede crecer en complejidad si las claves son dinámicas.

## Comparación

| Patrón      | Instancias | Por clave | Uso típico                       |
|-------------|------------|-----------|----------------------------------|
| Singleton   | 1          | No        | Logger, DB única                 |
| Monostate   | Múltiples  | N/A       | Configuración compartida         |
| Multiton    | Múltiples  | Sí        | Cache, temas, entornos de app    |
