# Dynamic Proxy Pattern

El patrón Dynamic Proxy permite crear objetos proxy en tiempo de ejecución que interceptan llamadas a métodos, agregando comportamiento sin modificar la clase original.

## ¿Por qué es funcional este ejemplo?

- `RealService` realiza una tarea concreta.
- `LoggingHandler` intercepta todas las llamadas al proxy.
- `App` genera un proxy dinámicamente con `Proxy.newProxyInstance`.

## Cuándo usarlo

- Cuando se necesita agregar lógica transversal (logging, seguridad, métricas).
- Cuando se quiere crear proxies sin escribir clases manualmente.
- Cuando se trabaja con frameworks como Spring AOP o Hibernate.

## Ventajas

- No requiere clases proxy estáticas.
- Altamente reutilizable.
- Permite desacoplar aspectos transversales.

## Desventajas

- Solo funciona con interfaces (en Java estándar).
- Requiere uso de reflexión (más costosa).
- Puede ser más difícil de debuggear.

## Comparación

| Técnica         | Tiempo de creación | Usa interfaces | Dinámico | Uso típico                 |
|----------------|---------------------|----------------|----------|----------------------------|
| Static Proxy   | Compilación         | Opcional       | No       | Clases proxy simples       |
| Dynamic Proxy  | Ejecución           | Sí             | Sí       | Logging, seguridad, AOP    |
| CGLIB Proxy    | Ejecución           | No (subclases) | Sí       | Spring, Hibernate internals|
