# Microkernel Architecture

La arquitectura Microkernel separa el núcleo mínimo del sistema de funcionalidades extendidas, que se implementan como plugins o módulos externos.

## ¿Por qué es funcional este ejemplo?

- `Kernel`: núcleo que gestiona los plugins.
- `Plugin`: interfaz base común.
- `ExportarPDFPlugin` y `ExportarExcelPlugin`: módulos que implementan funcionalidades opcionales.

## Cuándo usarlo

- En aplicaciones con funcionalidades extensibles o personalizables.
- Cuando se quiere permitir agregar nuevas features sin tocar el core.
- En apps de escritorio, IDEs, herramientas de automatización.

## Ventajas

- Alta extensibilidad.
- Independencia de módulos.
- Bajo acoplamiento.

## Desventajas

- Gestión de dependencias puede ser compleja.
- Mantenimiento de contratos entre núcleo y plugins.
- Dificultad para testing de integración si hay muchos módulos.

## Comparación

| Arquitectura      | Modularidad | Extensibilidad | Carga dinámica |
|-------------------|-------------|----------------|----------------|
| Microkernel       | Muy alta    | Muy alta       | Sí             |
| Monolítica        | Baja        | Baja           | No             |
| Plug-in Framework | Alta        | Alta           | Parcial        |
