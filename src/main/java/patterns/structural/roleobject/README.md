# Role Object Pattern

El patrón Role Object permite que un objeto adopte múltiples comportamientos (roles) en tiempo de ejecución sin recurrir a herencia múltiple o complejas jerarquías de clases.

## ¿Por qué es funcional este ejemplo?

- `Person` mantiene un mapa de roles asociados.
- Los roles (`CustomerRole`, `EmployeeRole`) implementan comportamiento específico.
- Los roles se asignan dinámicamente y se usan según el contexto.

## Cuándo usarlo

- Cuando se necesita que un objeto adopte distintos comportamientos según el escenario.
- Cuando se quiere evitar duplicar o fragmentar la lógica en jerarquías.
- Cuando el número de combinaciones de roles crece y se vuelve inmanejable con herencia.

## Ventajas

- Alta flexibilidad para agregar nuevos roles sin modificar la clase principal.
- Evita la herencia múltiple.
- Facilita el testing y la separación de responsabilidades.

## Desventajas

- Puede generar complejidad en el seguimiento de roles activos.
- Si se abusa, puede terminar en muchos objetos pequeños difíciles de rastrear.

## Comparación

| Patrón       | Roles dinámicos | Evita herencia múltiple | Uso típico                    |
|-------------|-----------------|-------------------------|------------------------------|
| Role Object | Sí              | Sí                      | Sistemas con múltiples contextos de actor |
| Strategy    | Sí (1 activo)   | Sí                      | Comportamiento intercambiable único |
| State       | Sí (1 activo)   | Sí                      | Comportamiento según estado interno |
