# Object Mother Pattern

El patrón Object Mother centraliza y estandariza la creación de objetos de prueba, evitando repetición de código y facilitando la creación de escenarios de prueba consistentes.

## ¿Por qué es funcional este ejemplo?

- `UserMother` provee métodos para crear instancias preconfiguradas de `User`.
- Los tests usan esos métodos para obtener objetos válidos rápidamente.
- Si el objeto de dominio cambia (por ejemplo, se agrega un campo obligatorio), solo modificás `UserMother`.

## Cuándo usarlo

- Cuando tu dominio requiere crear objetos con muchos campos obligatorios.
- Cuando se quiere definir varios escenarios de prueba reutilizables.
- Cuando se necesita evitar duplicar datos de prueba en cada test.

## Ventajas

- Reduce boilerplate en los tests.
- Centraliza la creación de datos.
- Mejora legibilidad y mantenibilidad de la suite de tests.

## Desventajas

- Si abusas, se puede terminar con muchos métodos duplicados o difíciles de mantener.
- A veces puede crecer en escenarios muy variados; en esos casos un **Test Data Builder** puede ser mejor.

## Comparación

| Patrón            | Reutiliza datos de prueba | Flexible en personalización | Uso típico           |
|-------------------|-------------------------|---------------------------|----------------------|
| Object Mother     | Sí                      | Media                      | Tests con objetos predefinidos |
| Test Data Builder | Sí                      | Alta                       | Tests con datos variables      |
| Inline Data       | No                      | N/A                        | Tests simples                  |
