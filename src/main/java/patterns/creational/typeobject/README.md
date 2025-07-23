# Type Object Pattern

El patrón Type Object permite representar “tipos” de objetos mediante instancias de una clase, en lugar de usar subclases, enums o estructuras condicionales.

## ¿Por qué es funcional este ejemplo?

- `CharacterClass` define datos compartidos entre personajes del mismo tipo.
- `GameCharacter` asocia un nombre y una clase de personaje.
- `App` muestra cómo distintos personajes pueden compartir tipos sin herencia ni enums.

## Cuándo usarlo

- Cuando se necesita crear muchas instancias que comparten un “tipo”.
- Cuando se quiere modificar o extender tipos en tiempo de ejecución.
- Cuando se quiere evitar jerarquías rígidas de clases.

## Ventajas

- Flexible y extensible.
- Facilita modificación y testeo.
- Evita condicionales duros o jerarquías innecesarias.

## Desventajas

- Puede ser overkill si se tiene pocos tipos.
- Menos explícito que enums o subclases si no se documenta bien.

## Comparación

| Técnica         | Rígido | Extensible | Reutilizable | Uso típico                      |
|------------------|--------|------------|--------------|---------------------------------|
| Subclases        | Sí     | Baja       | Baja         | Jerarquías fijas                |
| Enum + lógica    | Medio  | Media      | Media        | Casos fijos                     |
| Type Object      | No     | Alta       | Alta         | Juegos, sistemas de reglas      |
