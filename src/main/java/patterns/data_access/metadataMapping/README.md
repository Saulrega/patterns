# Metadata Mapping Pattern

Este patrón desacopla el mapeo entre objetos y tablas usando metadatos (archivos externos o anotaciones).

## ¿Por qué es funcional este patrón?

- Permite cambiar el mapeo sin recompilar código.
- Mejora la flexibilidad y separación de responsabilidades.
- Común en ORMs como Hibernate y frameworks configurables.

``` java 
    @Column(name = "correo_electronico")
    private String correo;
```

## Ejemplo

Este ejemplo define una clase `Cliente` sin lógica de persistencia. El mapeo entre atributos y columnas está definido en `mapping.json`. La clase `MetadataMapper` usa reflexión para acceder a los valores y realizar el mapeo.

## Cuándo usarlo

- Cuando necesitas mapeo flexible, modificable sin tocar el código fuente.
- Cuando quieres que la capa de dominio no tenga dependencias de persistencia.
