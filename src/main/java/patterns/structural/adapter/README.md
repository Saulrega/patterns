# Adapter Pattern

El patrón Adapter permite que clases con interfaces incompatibles trabajen juntas envolviendo una clase dentro de otra para que se comporte como la interfaz esperada.

## ¿Por qué es funcional este ejemplo?

- `MediaPlayer` define la interfaz esperada.
- `AdvancedMediaPlayer` es la interfaz del sistema existente (incompatible).
- `MediaAdapter` actúa como puente entre ambas.
- `AudioPlayer` usa el Adapter sin conocer los detalles de `AdvancedMediaPlayer`.

## Cuándo usarlo

- Cuando se necesita que clases existentes trabajen con nuevas interfaces.
- Cuando integras sistemas legacy o APIs de terceros.

## Ventajas

- Desacopla la conversión de interfaces.
- Facilita la reutilización de código existente.
- Limpia separación entre cliente y lógica adaptada.

## Desventajas

- Puede aumentar la complejidad si se tiene que adaptar muchos métodos o clases.
- Puede introducir sobrecarga innecesaria si no se justifica.

## Comparación

| Patrón   | Convierte interfaces | Reutiliza clases | Uso típico                      |
|----------|----------------------|------------------|---------------------------------|
| Adapter  | Sí                   | Sí               | Integrar APIs o clases viejas   |
| Bridge   | No (separa abstracción de implementación) | Sí | Desacoplar jerarquías complejas |
