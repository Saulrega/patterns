# Serialized Entity Pattern

Este patrón persiste entidades completas del dominio como objetos serializados (ej: JSON), en lugar de mapear cada atributo a columnas.

## ¿Por qué es funcional este ejemplo?

- La clase `Cliente` se guarda como JSON con toda su información.
- No se necesita una base de datos, solo almacenamiento de archivos.
- Ideal para almacenar snapshots, caché o entidades temporales.

## Cuándo usarlo

- Al usar bases de datos NoSQL (MongoDB, Redis, etc.).
- Cuando se guarda información como eventos o mensajes.
- Cuando no necesitas hacer consultas complejas sobre los campos.


## Ventajas

- Simplicidad y rapidez de implementación.
- Persistencia "atomic capsule" (todo o nada).
- Fácil de serializar a JSON, XML o binario.

## Desventajas

- No puedes consultar por campos individuales sin deserializar.
- Poca normalización o validación a nivel de almacenamiento.
