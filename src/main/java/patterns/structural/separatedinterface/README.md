# Separated Interface Pattern

El patrón Separated Interface define una interfaz pública separada de la implementación. Esto promueve el desacoplamiento y permite cambiar la implementación sin afectar a los clientes.

## ¿Por qué es funcional este ejemplo?

- `EmailService` define qué hace el servicio.
- `SmtpEmailService` implementa la lógica real de envío de email.
- El cliente (`App`) usa solo la interfaz, facilitando testeo y mantenimiento.

## Cuándo usarlo

- Cuando se tiene librerías o módulos donde se quiere exponer solo la API pública.
- Cuando se necesita cambiar la implementación sin romper clientes.
- Cuando usas inyección de dependencias o pruebas unitarias.

## Ventajas

- Bajo acoplamiento.
- Alta mantenibilidad y flexibilidad.
- Permite mocking o swapping de implementación fácilmente.

## Desventajas

- Puede agregar clases/boilerplate en sistemas simples.
- Necesita disciplina para no filtrar detalles de implementación en la API.

## Comparación

| Patrón               | Oculta implementación | Facilita testing | Cambia en runtime | Uso típico            |
|----------------------|----------------------|------------------|--------------------|----------------------|
| Separated Interface | Sí                   | Sí               | Parcial            | Librerías, servicios |
| Factory Method       | Parcial             | Parcial          | Sí                 | Crear instancias     |
| Dependency Injection | Sí                  | Sí               | Sí                 | Apps modulares       |
