# CQRS - Command Query Responsibility Segregation

CQRS separa las operaciones de lectura y escritura en modelos distintos para mejorar escalabilidad, performance y claridad de responsabilidades.

## ¿Por qué es funcional este ejemplo?

- `CreateProductCommand`: representa la intención de crear un producto.
- `ProductCommandHandler`: aplica la lógica de escritura.
- `ProductQueryHandler`: maneja solo las lecturas.
- `InMemoryProductRepository`: simula una persistencia compartida entre comandos y queries (pero en producción podrían ser repos separados).

## Cuándo usarlo

- Cuando se tiene reglas de negocio complejas en escritura y muchas vistas diferentes de lectura.
- En sistemas que escalan horizontalmente.
- Cuando se quiere auditar o versionar el modelo de escritura.

## Ventajas

- Separación clara de responsabilidades.
- Escalabilidad independiente para comandos y queries.
- Facilita performance tuning en lecturas.

## Desventajas

- Mayor complejidad inicial.
- Requiere sincronización si los modelos divergen.

## Comparación

| Patrón | Lectura/Escritura separadas | Escalable | Complejidad |
|--------|-----------------------------|-----------|-------------|
| CQRS   | Sí                          | Alta      | Media/Alta  |
| CRUD   | No                          | Baja      | Baja        |
| Event Sourcing + CQRS | Sí          | Muy Alta  | Alta        |
