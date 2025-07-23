# Feature Toggle Pattern

El patrón Feature Toggle permite activar o desactivar funcionalidades del sistema **en tiempo de ejecución**, sin hacer nuevos despliegues.

## ¿Por qué es funcional este ejemplo?

- `FeatureManager` gestiona banderas para cada feature.
- `Servicio` consulta si una funcionalidad está activa antes de ejecutarla.
- Puedes cambiar comportamientos sin redeploy.

## Cuándo usarlo

- Despliegue continuo / canary releases.
- Activar features en producción para ciertos usuarios.
- Realizar pruebas A/B o desactivar funcionalidades rotas.

## Ventajas

- Flexibilidad para activar/desactivar funciones en vivo.
- Reduce el riesgo en producción.
- Facilita el testing y rollback.

## Desventajas

- Código más complejo si hay muchas banderas.
- Requiere buena gestión para evitar "deuda técnica" con toggles viejos.
- Puede aumentar el riesgo si se deja lógica crítica desactivada.

## Comparación

| Enfoque               | Activación dinámica | Sin redeploy | Escalable |
|------------------------|---------------------|---------------|-----------|
| Feature Toggle         | ✅                  | ✅            | ✅        |
| Branch por entorno     | ❌                  | ❌            | ❌        |
| Deploy directo         | ❌                  | ❌            | ✅        |
