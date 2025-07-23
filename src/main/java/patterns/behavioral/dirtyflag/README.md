# Dirty Flag Pattern

El patrón Dirty Flag se utiliza para **evitar la ejecución de operaciones costosas** si el estado de un objeto no ha cambiado.

## ¿Por qué es funcional este ejemplo?

- `Modelo3D` lleva una bandera (`dirty`) que indica si debe renderizarse.
- `MotorRender` evita renderizar si el modelo no ha cambiado.
- Optimiza el rendimiento reduciendo operaciones innecesarias.

## Cuándo usarlo

- Cuando quieres evitar cálculos innecesarios.
- En renderizado gráfico, procesamiento de datos, sincronización, persistencia.
- Cuando tienes sistemas donde los cambios son esporádicos pero la operación de actualización es cara.

## Ventajas

- Ahorro de recursos.
- Fácil de implementar.
- Mejora de rendimiento.

## Desventajas

- Riesgo de inconsistencias si la bandera no se actualiza correctamente.
- Agrega lógica adicional a las clases.

## Comparación

| Enfoque               | Verifica cambios | Evita operaciones costosas | Simplicidad |
|------------------------|------------------|-----------------------------|-------------|
| Dirty Flag             | ✅               | ✅                          | Alta        |
| Operación directa      | ❌               | ❌                          | Muy alta    |
| Cache con timestamps   | ✅               | ✅                          | Media       |
