# Anti-Corruption Layer Pattern

El Anti-Corruption Layer (ACL) actúa como capa de traducción entre tu dominio y sistemas externos, protegiendo tus modelos internos de cambios y conceptos del sistema externo.

## ¿Por qué es funcional este ejemplo?

- El `ExternalOrderDto` representa el modelo del sistema externo.
- El `OrderTranslator` convierte ese modelo en un `Order` propio de nuestro dominio.
- Nuestro dominio no depende del sistema externo y define sus propias reglas (ej: transformar estado externo en un boolean `active`).

## Cuándo usarlo

- Cuando integras un sistema legacy o de un proveedor externo.
- Cuando se quiere proteger tu modelo de dominio de cambios en el sistema externo.
- En migraciones de sistemas, para aislar progresivamente partes legacy.

## Ventajas

- Aisla dependencias externas.
- Mantiene integridad y autonomía de tu dominio.
- Facilita cambios y evolución del sistema interno sin acoplarse al externo.

## Desventajas

- Introduce complejidad y costo de mantenimiento de la capa de traducción.
- Puede duplicar estructuras de datos en el corto plazo.

## Comparación

| Técnica                | Protege dominio | Requiere mapeo | Uso típico        |
|----------------------|-------------|-------------|----------------|
| Anti-Corruption Layer | Sí            | Sí            | Integraciones con legacy |
| Integración directa       | No           | No            | Sistemas chicos o triviales |
| Gateway Service         | Parcial         | Parcial          | Abstracción de endpoints externos |
