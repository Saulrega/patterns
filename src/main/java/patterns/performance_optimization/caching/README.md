# Caching Pattern (Temporary Storage)

El patrón Caching almacena resultados de operaciones costosas en un almacenamiento temporal para reutilizarlos posteriormente, mejorando rendimiento y reduciendo carga en recursos críticos.

## ¿Por qué es funcional este ejemplo?

- `CachingProxy` mantiene un mapa de resultados de `ExpensiveService`.
- La primera llamada computa y guarda en cache.
- La segunda llamada devuelve de cache en tiempo casi instantáneo.

## Cuándo usarlo

- Cuando se tienene operaciones costosas o lentas que se consultan frecuentemente.
- Cuando la respuesta puede reutilizarse sin necesidad de recalcular inmediatamente.
- En escenarios de lectura intensiva con datos relativamente estables.

## Ventajas

- Reduce latencia percibida por el usuario.
- Reduce consumo de CPU, I/O o ancho de banda.
- Mejora escalabilidad del sistema.

## Desventajas

- Cache desactualizado puede entregar datos obsoletos.
- Se necesita mecanismos de expiración o invalidación.
- Si el cache crece demasiado, puede consumir memoria innecesaria.

## Comparación

| Técnica        | Evita operación costosa | Mantiene consistencia | Uso típico                  |
|--------------|----------------------|------------------|---------------------------|
| Caching        | Sí                 | Parcial (depende estrategia) | Datos de lectura frecuentes |
| Lazy Loading     | Parcial           | Sí               | Inicializar objetos bajo demanda |
| Precomputing     | Parcial           | Sí               | Reportes, analytics pesados   |
