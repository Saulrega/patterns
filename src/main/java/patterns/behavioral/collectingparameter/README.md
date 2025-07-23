# Collecting Parameter Pattern

Este patrón se utiliza para **acumular información durante una operación compleja** (como una recursión o un recorrido) sin usar variables globales o estructuras externas.

## ¿Por qué es funcional este ejemplo?

- Se recorre recursivamente la estructura de departamentos.
- Se pasa una lista `List<Double>` como parámetro acumulador.
- No se usan variables estáticas ni globales.

## Cuándo usarlo

- Cuando necesitas recolectar múltiples resultados parciales.
- En árboles, grafos o estructuras jerárquicas.
- Para separar lógica de cálculo y acumulación.

## Ventajas

- Evita efectos secundarios globales.
- Flexible y reutilizable.
- Fácil de testear.

## Desventajas

- Puede requerir objetos adicionales para acumular.
- El parámetro extra puede ensuciar firmas de métodos si no se abstrae bien.

## Comparación

| Enfoque               | Acumula resultados | Necesita estructura externa | Reutilizable |
|------------------------|--------------------|-----------------------------|--------------|
| Collecting Parameter   | ✅                 | ❌                          | ✅           |
| Variable global        | ✅                 | ✅ (global)                 | ❌           |
| Retorno por método     | ❌ (uno a la vez)  | ❌                          | ❌           |
