# Transaction Script Pattern

Este patrón organiza la lógica de negocio en scripts alineados a transacciones del sistema, donde cada clase o función representa un flujo de negocio completo (ej. registrar cliente, procesar pedido, etc.).

## ¿Por qué es funcional este ejemplo?

- `ProcesarRegistroCliente` representa un caso de uso: registrar un cliente.
- Toda la lógica (validación + persistencia) está en el script.
- No hay separación estricta entre dominio y aplicación.

## Cuándo usarlo

- En aplicaciones CRUD o MVPs simples.
- Cuando estás iniciando una aplicación y quieres iterar rápido.
- Cuando la lógica de negocio es simple y lineal.

## Ventajas

- Simplicidad.
- Claridad en los flujos de negocio.
- Rápido de implementar.

## Desventajas

- Escala mal cuando hay muchas reglas de negocio.
- Difícil de reutilizar lógica entre scripts.
- Puede derivar en código duplicado y acoplado.

## Comparación

| Patrón              | Unidad lógica    | Estilo         | Escalabilidad |
|---------------------|------------------|----------------|---------------|
| Transaction Script  | Caso de uso      | Procedimental  | Baja/Media    |
| Domain Model        | Entidades ricas  | Orientado a objetos | Alta |
| Table Module        | Tabla completa   | Estructurado   | Media |
