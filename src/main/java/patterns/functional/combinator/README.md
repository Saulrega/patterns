# Combinator Pattern

El Combinator Pattern permite combinar funciones (validadores, parsers, transformadores) en componentes más complejos de forma declarativa y reusable.

## ¿Por qué es funcional este ejemplo?

- Los validadores se combinan usando `and()`, creando nuevas funciones sin duplicar lógica.
- Se pueden construir pipelines de validación dinámicamente.
- Es fácil extender con más combinadores (`or`, `negate`).

## Cuándo usarlo

- Cuando se quiere construir pipelines de transformación o validación.
- En parsers funcionales, donde se combinan reglas simples en estructuras más complejas.
- En APIs funcionales y frameworks de streams.

## Ventajas

- Modularidad extrema.
- Composición declarativa y reusable.
- Facilita testeo unitario de componentes simples.

## Desventajas

- Puede ser menos intuitivo para principiantes.
- A veces genera stacks de llamadas profundas (en lenguajes sin optimización tail-call).

## Comparación

| Técnica           | Componible | Modular | Uso típico                 |
|------------------|---------|---------|------------------------|
| Combinator         | Sí         | Sí        | Validación, parsers, pipelines |
| Condicionales         | No         | Parcial     | Lógica imperativa simple     |
| Chain of Responsibility | Parcial     | Parcial     | Flujo de ejecución dinámico     |
