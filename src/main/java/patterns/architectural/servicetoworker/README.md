# Service to Worker Pattern

Una evolución del patrón Front Controller que delega el trabajo a Actions especializadas. Divide claramente el flujo entre control, lógica y vista.

## ¿Por qué es funcional este ejemplo?

- `Dispatcher`: centraliza la entrada.
- `Action`: maneja la lógica de cada caso.
- `Response`: representa la vista.
- `Request`: simula una URL.

## Cuándo usarlo

- En aplicaciones web con múltiples rutas.
- Cuando se quiere separar control, lógica de negocio y presentación.
- En frameworks MVC tipo Struts, Spring MVC, ASP.NET MVC.

## Ventajas

- Claridad en la responsabilidad de cada parte.
- Código modular y desacoplado.
- Facilita testeo y mantenimiento.

## Desventajas

- Puede requerir más clases por caso de uso.
- Hay que mantener convenciones claras para evitar duplicación.

## Comparación

| Patrón           | Entrada centralizada | Separación de lógica | Escalabilidad |
|------------------|----------------------|------------------------|----------------|
| Service to Worker | Sí                  | Alta                   | Alta           |
| Page Controller   | No                  | Media                  | Media          |
| Front Controller  | Sí                  | Media                  | Alta           |
