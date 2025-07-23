# Patrón Commander

El patrón Commander se utiliza para coordinar transacciones distribuidas complejas en sistemas de microservicios, asegurando la consistencia y la integridad de los datos.

## ¿Por qué es funcional este ejemplo?

- `Commander` actúa como orquestador, coordinando los servicios de pago, envío y mensajería.
- Cada servicio es independiente, pero el `Commander` asegura que todos trabajen juntos para completar la operación.
- En caso de fallo, se pueden implementar acciones compensatorias para revertir operaciones anteriores.

## Cuándo usarlo

- En sistemas donde una operación involucra múltiples servicios distribuidos.
- Cuando se requiere garantizar la consistencia de datos en transacciones complejas.
- En arquitecturas de microservicios que necesitan coordinación entre servicios.

## Ventajas

- Desacopla la lógica de coordinación de los servicios individuales.
- Facilita la implementación de patrones como Saga o Two-Phase Commit.
- Mejora la mantenibilidad y escalabilidad del sistema.

## Desventajas

- Aumenta la complejidad del sistema.
- Requiere una gestión cuidadosa de errores y acciones compensatorias.

## Comparación

| Enfoque               | Coordinación de servicios | Manejo de errores | Complejidad |
|-----------------------|---------------------------|-------------------|-------------|
| Patrón Commander      | ✅                        | ✅                | Alta        |
| Llamadas directas     | ❌                        | ❌                | Baja        |
| Orquestación externa  | ✅                        | ✅                | Media       |
