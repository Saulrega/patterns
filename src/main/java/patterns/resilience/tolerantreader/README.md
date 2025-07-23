# Tolerant Reader Pattern

El Tolerant Reader Pattern diseña lectores de datos o parsers que **ignoran información desconocida**, evitando fallos ante cambios evolutivos en el esquema de los datos de entrada.

## ¿Por qué es funcional este ejemplo?

- Usa `optString` y `optInt` para extraer solo los campos conocidos.
- Ignora silenciosamente campos extra o desconocidos.
- Permite procesar mensajes extendidos o con nuevos campos sin fallar.

## Cuándo usarlo

- Cuando tu sistema consume datos de otros sistemas que evolucionan en el tiempo.
- En protocolos de comunicación, APIs y mensajería entre servicios.
- Cuando se quiere mantener compatibilidad de versiones en clientes y servidores.

## Ventajas

- Alta resiliencia ante cambios de esquema.
- Facilita evolución de sistemas distribuidos sin romper clientes.
- Reduce coupling entre productor y consumidor de datos.

## Desventajas

- se puede pasar por alto cambios importantes si no logueás o controlás los campos desconocidos.
- En algunos casos puede esconder errores de integración o malformaciones de datos.

## Comparación

| Técnica             | Ignora campos desconocidos | Falla ante datos inesperados | Uso típico            |
|--------------------|-------------------------|-------------------------|----------------------|
| Tolerant Reader       | Sí                      | No                      | APIs, protocolos flexibles |
| Strict Reader          | No                      | Sí                      | Protocolos estrictos       |
| Schema Validation      | Parcial                 | Sí                      | Validación formal de datos |
