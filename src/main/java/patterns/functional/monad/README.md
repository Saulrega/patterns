# Monad Pattern

El Monad Pattern encapsula un valor en un contenedor y permite aplicar transformaciones (map, flatMap) sin romper el flujo del cómputo ni preocuparse por el contexto (nulos, errores, listas, etc).

## ¿Por qué es funcional este ejemplo?

- `Monad.of` crea un wrapper con un valor.
- `map` transforma el valor dentro del contexto del wrapper.
- `flatMap` encadena transformaciones que ya retornan un Monad, evitando anidación.

## Cuándo usarlo

- Cuando se necesita componer transformaciones de datos con control de contexto.
- Para manejar nulabilidad, errores o efectos secundarios de forma segura.
- En construcción de APIs funcionales.

## Ventajas

- Alto nivel de composición y declaratividad.
- Código más limpio y seguro.
- Patrón base para muchas abstracciones funcionales (Optional, Stream, Future).

## Desventajas

- Verbosidad en Java comparado con lenguajes funcionales puros.
- Curva de aprendizaje para desarrolladores nuevos en el paradigma.

## Comparación

| Técnica            | Encapsula contexto | Encadenable | Manejo de errores/nulos |
|-------------------|------------------|-------------|---------------------|
| Monad               | Sí                    | Sí               | Sí                  |
| Función simple       | No                   | No              | No                   |
| Try-catch manual       | Parcial               | No              | Parcial               |
