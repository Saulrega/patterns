# Trampoline Pattern

El Trampoline Pattern transforma recursión profunda en una secuencia de pasos diferidos, ejecutados iterativamente para evitar desbordamiento de pila.

## ¿Por qué es funcional este ejemplo?

- Se encapsula cada llamada recursiva en `Trampoline.more`.
- `run()` itera sobre los pasos hasta obtener el resultado.
- Se ejecuta suma de 100,000 números sin error de pila.

## Cuándo usarlo

- Cuando se necesita recursión profunda en Java.
- Para emular tail recursion optimization.
- En procesamiento funcional de listas o estructuras recursivas.

## Ventajas

- Evita StackOverflowError.
- Se mantiene estilo funcional y declarativo.
- Patrón genérico y reusable.

## Desventajas

- Más verboso que recursión directa.
- Ligero overhead de heap comparado con recursión de pila.

## Comparación

| Técnica            | Seguro en recursión profunda | Tail-call optimization | Uso típico         |
|-------------------|------------------------|-------------------|-----------------|
| Trampoline          | Sí                          | Sí (emulado)          | Recursión pesada |
| Recursión directa     | No                         | No                    | Recursión simple   |
| Bucle imperativo        | Sí                         | N/A                   | Algoritmo iterativo  |
