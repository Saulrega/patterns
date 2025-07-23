# Monolithic Architecture

Una arquitectura donde toda la aplicación se ejecuta como una única unidad. Todo el código, lógica y datos están centralizados.

## ¿Por qué es funcional este ejemplo?

- No hay separación entre capas: datos, lógica y UI están en el mismo archivo.
- Todo corre en un único proceso.
- Cambios y despliegues afectan a toda la app.

## Cuándo usarlo

- Para MVPs, prototipos, o apps simples.
- Cuando se quiere deployar rápido sin complejidad.
- Cuando tu equipo es chico o tienes poco tráfico.

## Ventajas

- Simple de entender, desarrollar y deployar.
- Ideal para empezar rápido.
- No hay complejidad de red o arquitectura distribuida.

## Desventajas

- Se vuelve inmanejable al escalar.
- Cada cambio implica redeployar todo.
- No escala por módulo, ni horizontalmente.

## Comparación

| Arquitectura | Complejidad inicial | Escalabilidad | Deploy independiente |
|--------------|----------------------|----------------|------------------------|
| Monolithic   | Muy baja             | Baja           | No                     |
| Modular Monolith | Media           | Media          | Parcial (por módulo)   |
| Microservices | Alta                | Alta           | Sí                     |
