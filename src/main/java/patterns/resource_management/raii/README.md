# Resource Acquisition Is Initialization (RAII)

El patrón RAII liga la adquisición de un recurso a la inicialización de un objeto, garantizando su liberación al finalizar el ciclo de vida del objeto.

## ¿Por qué es funcional este ejemplo?

- `BufferedReader` se adquiere dentro de un bloque try-with-resources.
- El recurso se libera automáticamente cuando termina el bloque.
- Protege de fugas de recursos ante excepciones o retornos tempranos.

## Cuándo usarlo

- Cuando se trabajan con recursos externos que requieren liberación explícita.
- En lenguajes con destructores determinísticos (C++, Rust) o equivalentes de manejo de recursos (Java try-with-resources).

## Ventajas

- Manejo seguro y automático de recursos.
- Evita fugas de memoria o de recursos.
- Código más conciso y robusto.

## Desventajas

- En lenguajes con GC (como Java), la destrucción del objeto no siempre es inmediata (por eso se usa try-with-resources).

## Comparación

| Técnica          | Libera recursos automáticamente | Determinística | Uso típico               |
|------------------|-----------------------------|---------------|------------------------|
| RAII (C++)        | Sí                         | Sí            | Locks, memoria nativa  |
| try-with-resources (Java) | Sí               | Sí            | Streams, DB, archivos  |
| finally manual     | Parcial                  | Parcial       | Recursos en bloques try |
