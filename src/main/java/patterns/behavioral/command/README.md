# Command Pattern

El patrón Command encapsula una solicitud como un objeto. Esto permite parametrizar acciones, hacer colas, logs, y habilitar deshacer (undo) fácilmente.

## ¿Por qué es funcional este ejemplo?

- `ComandoEncenderLuz` y `ComandoApagarLuz` encapsulan operaciones sobre el receptor (`Luz`).
- El `Interruptor` actúa como invocador y es desacoplado del receptor.
- Puedes reemplazar dinámicamente el comando a ejecutar.

## Cuándo usarlo

- Menús, botones o interfaces que disparan acciones.
- Sistemas que requieren macros o secuencias de comandos.
- Cuando necesitas mantener historial de comandos.

## Ventajas

- Desacopla el invocador del receptor.
- Facilita deshacer/rehacer.
- Fácil de extender y registrar comandos.

## Desventajas

- Puede aumentar la cantidad de clases.
- Puede ser excesivo para operaciones simples.

## Comparación

| Enfoque               | Desacoplamiento | Reutilizable | Permite Undo |
|------------------------|----------------|--------------|--------------|
| Command Pattern        | ✅              | ✅            | ✅            |
| Llamada directa        | ❌              | ❌            | ❌            |
| Strategy Pattern       | ✅              | ✅            | ❌ (sin historial) |
