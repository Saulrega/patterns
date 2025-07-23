# Marker Interface Pattern

Una Marker Interface (interfaz marcador) es una interfaz vacía usada para marcar o etiquetar clases, habilitando un comportamiento especial en tiempo de compilación o ejecución.

## ¿Por qué es funcional este ejemplo?

- `Auditable` no tiene métodos: solo marca.
- `AuditProcessor` revisa en runtime si el objeto es `instanceof Auditable`.
- El comportamiento de auditoría depende de la presencia de la marca.

## Cuándo usarlo

- Cuando se necesita marcar clases para reflexión o chequeos dinámicos.
- Cuando se quiere mantener el sistema flexible sin agregar métodos a una jerarquía.
- Cuando se necesita indicar capacidades o características de forma declarativa.

## Ventajas

- Simple de implementar.
- Útil para interoperar con frameworks/infraestructura.
- No rompe jerarquías ni contratos.

## Desventajas

- Poca expresividad (no comunica qué comportamiento realmente implica).
- Puede ser reemplazado con anotaciones modernas en Java (más flexibles).

## Comparación

| Técnica            | Métodos | Propósito               | Uso típico               |
|--------------------|---------|-------------------------|--------------------------|
| Marker Interface   | No      | Etiquetar/clasificar    | Serializable, Cloneable  |
| Anotación          | N/A     | Más flexible            | Spring, JPA, frameworks  |
| Normal Interface   | Sí      | Contrato funcional      | Services, componentes    |
