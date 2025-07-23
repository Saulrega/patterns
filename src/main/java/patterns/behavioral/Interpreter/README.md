# Interpreter Pattern

Este patrón modela una gramática simple como un conjunto de clases, donde cada clase representa una regla gramatical y permite construir árboles sintácticos que se pueden interpretar.

## ¿Por qué es funcional este ejemplo?

- Define una jerarquía de expresiones (`Expresion`, `Constante`, `Suma`, `Multiplicacion`).
- Permite construir una estructura tipo árbol para representar y evaluar expresiones.
- Sigue el principio de diseño **"una clase por regla gramatical"**.

## Cuándo usarlo

- Para interpretar comandos, fórmulas, expresiones lógicas o reglas.
- Para construir árboles de ejecución evaluables.
- En sistemas con muchas reglas que cambian dinámicamente.

## Ventajas

- Fácil de extender con nuevas reglas.
- Modelo claro y orientado a objetos.
- Ideal para construir DSLs internos.

## Desventajas

- Puede generar muchas clases si la gramática es grande.
- Menor rendimiento para lenguajes complejos.
- No apto para lenguajes formales grandes (usar parser generators).

## Comparación

| Enfoque             | Extensible | Estructura clara | Rendimiento |
|---------------------|------------|------------------|-------------|
| Interpreter Pattern | ✅         | ✅               | Medio       |
| Eval + Strings      | ❌         | ❌               | Medio       |
| Parser externo      | ✅         | ✅               | ✅           |
