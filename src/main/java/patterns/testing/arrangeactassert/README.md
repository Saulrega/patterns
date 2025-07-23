# Arrange / Act / Assert Pattern

El patrón Arrange/Act/Assert es una convención para estructurar tests unitarios en tres partes claramente diferenciadas:

1️⃣ **Arrange:** Preparar datos y dependencias.  
2️⃣ **Act:** Ejecutar el comportamiento a probar.  
3️⃣ **Assert:** Verificar el resultado esperado.

## ¿Por qué es útil este patrón?

- Mejora la legibilidad y el mantenimiento de tests.
- Facilita identificar rápidamente fallas y entender el flujo de la prueba.
- Se adapta a cualquier lenguaje y framework de testing.

## Cuándo usarlo

- Siempre que escribas tests unitarios o de integración.
- Cuando se quiere aplicar buenas prácticas de clean code en tests.
- Al escribir documentación viva para tu código (tests = specs).

## Ventajas

- Simple y universal.
- Favorece consistencia en suites de tests grandes.
- Ayuda a escribir tests auto-explicativos.

## Desventajas

- No soluciona problemas de diseño de tests por sí solo (es solo estructura).

## Comparación

| Técnica        | Estructura clara | Foco en flujo de test | Uso típico       |
|----------------|-----------------|----------------------|------------------|
| AAA            | Sí              | Sí                   | Tests unitarios  |
| Given/When/Then | Sí             | Parcial              | BDD / specs      |
| Inline tests   | No              | No                   | Tests improvisados |
