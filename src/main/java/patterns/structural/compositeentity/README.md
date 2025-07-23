# Composite Entity Pattern

El patrón Composite Entity se usa para representar una entidad compuesta que agrupa objetos dependientes y los gestiona como una unidad coherente.

## ¿Por qué es funcional este ejemplo?

- `DependentObject1` y `DependentObject2` son los datos individuales.
- `CoarseGrainedObject` los agrupa y centraliza el manejo.
- `CompositeEntity` expone una interfaz compacta.
- `Client` interactúa con todo sin conocer los detalles internos.

## Cuándo usarlo

- Cuando se necesita representar un conjunto de objetos como una entidad lógica única.
- Común en aplicaciones enterprise o sistemas de dominio complejo.

## Ventajas

- Encapsula lógica de composición y gestión.
- Facilita el mantenimiento y la consistencia.
- Permite abstraer la complejidad de múltiples objetos.

## Desventajas

- Puede ocultar demasiados detalles, complicando debugging.
- No es tan útil si las entidades son independientes.

## Comparación

| Patrón           | Agrupación | Transparencia | Uso típico                          |
|------------------|------------|---------------|-------------------------------------|
| Composite Entity | Lógica     | Total         | Java EE, modelos empresariales      |
| Composite        | Estructura | Parcial       | Árboles, UIs                        |
| DTO / Aggregate  | Datos      | Media         | Transporte, agregación de valores   |
