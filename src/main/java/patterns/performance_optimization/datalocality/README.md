# Data Locality Pattern

El patrón Data Locality busca organizar los datos en estructuras contiguas en memoria para maximizar la eficiencia de caché de CPU, reduciendo tiempos de acceso y mejorando performance.

## ¿Por qué es funcional este ejemplo?

- Procesar un array de objetos permite a la CPU precargar bloques contiguos de memoria en la caché.
- Procesar una LinkedList implica saltar entre referencias dispersas en la memoria heap, causando fallos de caché y peor rendimiento.

## Cuándo usarlo

- Cuando se itera sobre grandes volúmenes de datos en bucles intensivos.
- Cuando el cuello de botella está en el acceso a memoria más que en la computación.
- En motores de juego, gráficos, simulaciones físicas, big data processing.

## Ventajas

- Mejora significativa de performance en operaciones de lectura/escritura repetitivas.
- Uso más eficiente de la jerarquía de memoria (L1, L2, L3 caches).

## Desventajas

- Puede requerir cambios estructurales en el modelo de datos.
- Menos flexible en algunos diseños OO (ej: menos uso de objetos dispersos).

## Comparación

| Técnica       | Mejora localidad de datos | Acceso contiguo | Uso típico               |
|-------------|----------------------|---------------|------------------------|
| Array         | Sí                | Sí             | Procesamiento masivo   |
| LinkedList     | No               | No             | Inserciones/remociones frecuentes |
| Buffer optimizado | Sí           | Sí             | Motores gráficos, simuladores  |
