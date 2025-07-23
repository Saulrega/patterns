# Dependency Injection

Dependency Injection (DI) es un principio de diseño que permite inyectar dependencias a una clase desde el exterior, en lugar de que la clase las cree directamente.

## ¿Por qué es funcional este ejemplo?

- `MessageService` es una abstracción para servicios de mensajería.
- `EmailService` y `SMSService` son implementaciones concretas.
- `Notifier` depende de `MessageService` pero no sabe qué tipo exacto está usando.
- `App` decide qué implementación inyectar.

## Cuándo usarlo

- Siempre que se quiere bajo acoplamiento entre clases.
- Cuando se necesita cambiar comportamientos fácilmente (ej: mocks en testing).

## Ventajas

- Mayor testabilidad (se pueden inyectar mocks fácilmente).
- Bajo acoplamiento = mayor mantenibilidad.
- Alto cumplimiento del principio de inversión de dependencias (D de SOLID).

## Desventajas

- Requiere más infraestructura si no usas un framework (Spring, Guice, etc).
- Puede ser overkill para apps muy simples.

## Tipos de inyección

- Constructor Injection ✅ (usado en el ejemplo)
- Setter Injection
- Interface Injection (menos común)

## Comparación

| Técnica                    | Flexibilidad | Testabilidad | Uso típico                         |
|---------------------------|--------------|--------------|------------------------------------|
| Constructor Injection     | Alta         | Alta         | Dependencias obligatorias          |
| Setter Injection          | Media        | Alta         | Dependencias opcionales            |
| Service Locator (anti-patrón) | Alta    | Baja         | Uso desaconsejado, rompe inversion |

