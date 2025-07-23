# Data Transfer Object (DTO) Pattern

El patrón DTO encapsula datos simples para ser transferidos entre capas del sistema o entre servicios. Suele ser plano (sin lógica de negocio) y es usado para transportar datos de forma eficiente y segura.

## ¿Por qué es funcional este ejemplo?

- `UserEntity` contiene información completa, incluida sensible.
- `UserDTO` contiene solo los datos que queremos exponer.
- `UserMapper` se encarga de la conversión entre entidad y DTO.

## Cuándo usarlo

- Cuando se necesita mover datos entre capas, especialmente desde/ hacia APIs o UIs.
- Cuando se quiere proteger tu modelo de dominio de ser expuesto directamente.
- Cuando se necesita reducir el tráfico en redes o APIs remotas.

## Ventajas

- Separa datos expuestos de lógica interna.
- Reduce acoplamiento entre capas.
- Mejora la seguridad (no se exponen datos sensibles).
- Ideal para APIs REST.

## Desventajas

- Puede ser redundante si el modelo ya es simple.
- Necesita lógica de mapeo (aunque puede automatizarse con MapStruct, ModelMapper, etc).

## Comparación

| Técnica | Contiene lógica | Exposición | Uso típico               |
|--------|------------------|-------------|--------------------------|
| DTO    | No               | Externa     | APIs, transporte de datos|
| Entity | Sí               | Interna     | Dominio, persistencia    |
| ViewModel | Opcional      | Presentación| Frontend / UI            |
