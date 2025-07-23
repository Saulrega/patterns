# Model-View-Intent (MVI)

MVI es un patrón unidireccional y reactivo donde el usuario emite `Intents`, que son procesados por un `Reducer`, el cual actualiza el `Model`, y finalmente se renderiza la `View`.

## ¿Por qué es funcional este ejemplo?

- `ContadorIntent`: describe la intención del usuario.
- `ContadorReducer`: es pura, convierte estado + evento en nuevo estado.
- `ContadorState`: es inmutable y representa el único source of truth.
- `ContadorView`: renderiza únicamente en base al estado.

## Cuándo usarlo

- En aplicaciones altamente interactivas.
- Si se quiere una UI predecible y fácil de testear.
- Cuando usas frameworks reactivos o funcionales.

## Ventajas

- Código puramente funcional.
- Testeabilidad extrema (reducers y estados).
- Fácil de debuggear: cada acción produce un único estado.

## Desventajas

- Verborrea (boilerplate) si no se tiene tooling.
- Curva de aprendizaje para equipos acostumbrados a MVC/MVVM.
- Difícil de mantener si no se documentan bien los estados.

## Comparación

| Patrón | Flujo de datos | Inmutabilidad | Testeabilidad | Complejidad |
|--------|----------------|----------------|----------------|-------------|
| MVI    | Unidireccional | Alta           | Muy Alta       | Media/Alta  |
| MVC    | Bidireccional  | Baja           | Media          | Baja        |
| MVVM   | Unidireccional (binding) | Media | Alta     | Media        |
| Redux  | Unidireccional | Alta           | Muy Alta       | Alta        |
****