# Parameter Object Pattern

El Parameter Object Pattern encapsula varios parámetros relacionados en un solo objeto para simplificar firmas de métodos, mejorar legibilidad y hacer el código más robusto frente a cambios.

## ¿Por qué es funcional este ejemplo?

- `UserSearchParams` agrupa parámetros de búsqueda.
- `UserService` recibe un solo objeto en lugar de múltiples argumentos.
- La firma del método es más limpia y fácil de mantener.

## Cuándo usarlo

- Cuando se tiene métodos con muchos parámetros.
- Cuando los parámetros tienen sentido lógico de viajar juntos.
- Cuando se quiere extender o refactorizar APIs sin romper compatibilidad.

## Ventajas

- Mejora legibilidad y mantenimiento.
- Agrupa datos relacionados de forma natural.
- Facilita evolutividad (agregar/quitar campos).

## Desventajas

- Puede ser overkill para métodos con pocos parámetros.
- Si abusas, se puede terminar con clases DTO innecesarias.

## Comparación

| Técnica         | Agrupa parámetros | Mejora mantenibilidad | Introduce clase extra | Uso típico               |
|-----------------|-------------------|-----------------------|----------------------|-------------------------|
| Parameter Object | Sí               | Sí                    | Sí                   | APIs con firmas largas   |
| Argumentos sueltos | No             | No                    | No                   | Métodos simples         |
| Builder          | Sí (opcional)     | Sí                    | Sí                   | Creación flexible de objetos |
