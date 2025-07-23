# Map Reduce Pattern

El patrón Map Reduce procesa colecciones de datos en dos fases: Map (transformación de cada elemento) y Reduce (combinación de los resultados).

## ¿Por qué es funcional este ejemplo?

- En el primero, se mapean palabras a longitudes y sumamos para obtener la longitud total.
- En el segundo, se filtran números pares y los sumamos.
- Todo se hace de forma declarativa y eficiente usando streams.

## Cuándo usarlo

- Procesamiento de datos en colecciones.
- Operaciones de agregación y estadísticas.
- Construir pipelines de datos modulares.

## Ventajas

- Modularidad y separación de pasos (transformación y agregación).
- Patrón natural para paralelizar.
- Amplio soporte en frameworks de datos y APIs funcionales (Streams en Java).

## Desventajas

- En Java, el encadenamiento puede ser menos intuitivo que en lenguajes puramente funcionales.
- En grandes volúmenes de datos, hay que monitorear consumo de memoria.

## Comparación

| Técnica         | Declarativo | Paralelizable | Modular |
|----------------|-----------|--------------|--------|
| Map Reduce      | Sí             | Sí                | Alta       |
| Bucle Imperativo | No            | Parcial            | Baja        |
| Recursión Manual  | Parcial        | Parcial           | Media      |
