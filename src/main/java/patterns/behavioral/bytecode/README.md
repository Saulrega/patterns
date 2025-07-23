# Bytecode Pattern

El patrón Bytecode permite representar y ejecutar lógica mediante una serie de instrucciones codificadas (opcodes) que se interpretan en tiempo de ejecución. Es la base de lenguajes como Java, Python, y Lua.

## ¿Por qué es funcional este ejemplo?

- Se definen instrucciones simples (`ADD`, `PRINT`) que operan sobre una pila.
- El programa es una lista de instrucciones que se ejecutan secuencialmente.
- La lógica está desacoplada: la instrucción no conoce su contexto exterior.

## Cuándo usarlo

- En motores de scripting internos.
- En interpretes o compiladores simples.
- Cuando se requiere lógica ejecutable en tiempo de ejecución configurable o segura.

## Ventajas

- Extremadamente flexible y extensible.
- Permite representar lógica de forma compacta.
- Simula un motor de ejecución muy cercano a lo que hace la JVM o la Python VM.

## Desventajas

- Menos legible para casos simples.
- Puede ser complejo de depurar.
- El rendimiento depende del intérprete.

## Comparación con otros enfoques

| Enfoque           | Acoplamiento | Flexibilidad | Interpretación |
|------------------|---------------|--------------|----------------|
| Bytecode Pattern | Bajo          | Alta         | En tiempo real |
| Command Pattern  | Medio         | Media        | General        |
| Strategy Pattern | Medio         | Alta         | Estática       |
