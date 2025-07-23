# Composite Pattern

El patrón Composite permite tratar objetos individuales y contenedores de objetos de forma uniforme. Es ideal para estructuras jerárquicas como árboles, menús o sistemas de archivos.

## ¿Por qué es funcional este ejemplo?

- `FileSystemComponent` define una interfaz común.
- `FileLeaf` implementa un nodo simple (archivo).
- `FolderComposite` puede contener múltiples `FileSystemComponent`, incluso otros folders.

## Cuándo usarlo

- Cuando se quiere modelar estructuras en forma de árbol.
- Cuando se quiere tratar elementos individuales y grupos de forma uniforme.

## Ventajas

- Estructura jerárquica clara.
- Bajo acoplamiento entre clientes y objetos.
- Permite añadir nuevos nodos sin romper nada.

## Desventajas

- Puede ser complejo si el árbol es muy grande.
- Las operaciones específicas pueden necesitar type-checking (si no se manejan bien con interfaces).

## Comparación

| Patrón     | Organización | Estructura | Uso típico                   |
|------------|--------------|------------|------------------------------|
| Composite  | Jerárquica   | Árbol      | UI, menús, file systems      |
| Decorator  | Lineal       | Encapsulado| Añadir comportamiento dinámico |
| Bridge     | Paralela     | Separada   | Vistas vs plataformas        |
