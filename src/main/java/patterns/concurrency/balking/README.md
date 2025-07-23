# Balking Pattern

El Balking Pattern ignora (balk) operaciones cuando un objeto **no está en el estado adecuado** para ejecutarlas.

## ¿Por qué es funcional este ejemplo?

- `saving` indica si ya hay un guardado en curso.
- Si otro thread llama a `save()` mientras guarda, se ignora la operación.
- Protege el objeto de estados inválidos o procesos redundantes.

## Cuándo usarlo

- En inicialización de recursos costosos (única vez).
- Para evitar llamadas repetidas a procesos largos.
- En operaciones donde solo tiene sentido ejecutar bajo ciertas condiciones.

## Ventajas

- Protege consistencia interna del objeto.
- Simple de implementar.
- Reduce carga innecesaria.

## Desventajas

- El cliente **no recibe feedback** de *cuándo* puede reintentar.
- Puede ser ineficiente si se quiere reintentar automáticamente (en ese caso usarías Guarded Suspension).

## Comparación

| Técnica              | Ignora si no es posible | Bloquea hasta posible | Usa memoria extra |
|--------------------|--------------------|--------------------|----------------|
| Balking Pattern        | Sí                    | No                   | Baja            |
| Guarded Suspension      | No                   | Sí                   | Baja            |
| Queue + Buffer          | No                   | No                   | Media/Alta        |
