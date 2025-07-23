# Monostate Pattern

El patrón Monostate permite múltiples instancias de una clase que comparten el mismo estado interno. Se logra declarando las variables como estáticas dentro de una clase común.

## ¿Por qué es funcional este ejemplo?

- `Config` parece una clase normal, pero sus propiedades son estáticas.
- Todas las instancias acceden y modifican el mismo estado.
- `App` demuestra que cambios en una instancia se reflejan en las otras.

## Cuándo usarlo

- Cuando se necesita un estado global pero se quiere evitar las restricciones del Singleton.
- Cuando se quiere preservar la capacidad de extender o testear con objetos nuevos.

## Ventajas

- Compatible con herencia y polimorfismo.
- Más testeable que Singleton.
- Más intuitivo en algunos casos donde se quiere que el objeto “parezca” nuevo, pero mantenga estado compartido.

## Desventajas

- No queda tan explícito que el estado es global.
- Puede causar efectos colaterales difíciles de detectar si no se documenta bien.

## Comparación

| Patrón      | Instancias | Estado Compartido | Testabilidad | Uso típico         |
|-------------|------------|-------------------|--------------|--------------------|
| Singleton   | 1          | Sí                | Baja         | Loggers, DB conns  |
| Monostate   | Múltiples  | Sí                | Alta         | Config, Flags, etc |
