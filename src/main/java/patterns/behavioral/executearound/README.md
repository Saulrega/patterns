# Execute Around Pattern

Este patrón encapsula la lógica que debe ejecutarse **antes y después** de una acción central, permitiendo **pasar la parte variable como una función o lambda**.

## ¿Por qué es funcional este ejemplo?

- `ArchivoHandler` maneja abrir y cerrar el archivo.
- El código que se pasa como lambda (`ArchivoOperacion`) es la parte variable.
- Se reduce la repetición y se mejora la limpieza del código.

## Cuándo usarlo

- Cuando necesitas lógica común (ej. abrir/cerrar, inicio/fin) que rodea una operación personalizada.
- Cuando usas programación funcional y lambdas.
- En manejo de recursos, logging, validaciones, transacciones.

## Ventajas

- Reutilización de código estructural.
- Alto desacoplamiento.
- Compatible con lambdas/funciones de alto orden.

## Desventajas

- Puede ser excesivo para casos simples.
- Menor legibilidad si se abusa de funciones anónimas.

## Comparación

| Enfoque                  | Reutiliza envoltorio | Código centralizable | Usa lambdas |
|--------------------------|----------------------|------------------------|-------------|
| Execute Around Pattern   | ✅                   | ✅                     | ✅          |
| Código duplicado         | ❌                   | ❌                     | ❌          |
| Template Method          | ✅                   | ✅                     | ❌          |
