# Chain of Responsibility Pattern

Este patrón permite enviar una solicitud a través de una **cadena de objetos**, donde **cada uno decide si la maneja o la pasa al siguiente**.

## ¿Por qué es funcional este ejemplo?

- La clase `ManejadorBase` permite encadenar manejadores.
- `ManejadorEmail`, `ManejadorSMS` y `ManejadorPush` manejan tipos específicos.
- Si ninguno la maneja, se imprime un mensaje indicando que no hay handler.

## Cuándo usarlo

- Cuando hay múltiples opciones para manejar una solicitud.
- Cuando el manejo debe ser **configurable o extensible sin modificar código existente**.
- En validadores, filtros, middlewares, autorizaciones, etc.

## Ventajas

- Desacopla emisores y receptores.
- Permite modificar el flujo fácilmente.
- Facilita la extensión sin romper el código actual (Open/Closed).

## Desventajas

- El debugging puede ser complejo si la cadena es larga.
- Puede ser difícil de mantener si no se documenta bien la secuencia.

## Comparación

| Patrón                   | Flujo flexible | Puede delegar | Uso común         |
|--------------------------|----------------|----------------|-------------------|
| Chain of Responsibility  | ✅              | ✅              | Middlewares, validadores |
| Command                  | ❌              | ❌              | Menús, botones    |
| Strategy                 | ❌              | ❌              | Algoritmos        |
