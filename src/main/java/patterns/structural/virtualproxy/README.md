# Virtual Proxy Pattern

El Virtual Proxy actúa como sustituto de un objeto costoso de crear o cargar. Inicializa (lazy load) el objeto real solo cuando es necesario.

## ¿Por qué es funcional este ejemplo?

- `ProxyImage` simula la presencia de una imagen pesada sin cargarla inmediatamente.
- La imagen real (`RealImage`) se instancia y carga solo en la primera llamada a `display()`.
- Las siguientes llamadas reutilizan el objeto real.

## Cuándo usarlo

- Cuando la creación de un objeto es costosa y solo se quiere hacerlo si es estrictamente necesario.
- Cuando se necesita controlar acceso o gestionar recursos de forma eficiente.
- En escenarios gráficos, documentos, streaming de datos pesados.

## Ventajas

- Ahorra memoria y mejora tiempos de respuesta inicial.
- Encapsula la lógica de inicialización perezosa (lazy loading).
- Transparente para el cliente: el cliente solo usa la interfaz `Image`.

## Desventajas

- Mayor complejidad de código.
- Si la inicialización real siempre es necesaria, el beneficio se reduce.

## Comparación

| Patrón        | Controla acceso | Lazy loading | Uso típico                |
|--------------|----------------|------------|-------------------------|
| Virtual Proxy | Sí            | Sí         | Carga de objetos pesados |
| Protection Proxy | Sí         | No         | Seguridad, permisos      |
| Decorator     | Parcial       | No         | Añadir comportamiento     |
