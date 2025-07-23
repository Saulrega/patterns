# Pipe and Filter Pattern

Un patrón donde una secuencia de filtros transforma datos paso a paso, encadenados como una pipeline.

## ¿Por qué es funcional este ejemplo?

- Cada `Filtro` realiza una transformación simple.
- Los filtros están desacoplados.
- La cadena de procesamiento es clara y extensible.

## Cuándo usarlo

- Procesamiento de texto, imágenes, audio, etc.
- Pipelines de validación o transformación.
- ETL, compiladores, procesamiento de logs.

## Ventajas

- Altamente modular y extensible.
- Filtros reutilizables.
- Fácil de paralelizar si se necesita.

## Desventajas

- Puede generar overhead si hay demasiados pasos triviales.
- Difícil mantener contexto entre filtros si no se estructura bien.
- Orden sensible: mal orden produce errores sutiles.

## Comparación

| Patrón           | Modularidad | Flujo de datos | Reutilizable |
|------------------|-------------|----------------|---------------|
| Pipe and Filter  | Muy alta    | Lineal         | Sí            |
| Layered          | Media       | Jerárquico     | Parcial       |
| Event-Driven     | Alta        | Reactivo       | Sí            |
