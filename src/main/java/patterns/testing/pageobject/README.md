# Page Object Pattern

El patrón Page Object encapsula la estructura y el comportamiento de una página web o pantalla de UI en una clase, mejorando el mantenimiento y legibilidad de los tests de UI automatizados.

## ¿Por qué es funcional este ejemplo?

- `LoginPage` y `HomePage` definen métodos que modelan acciones del usuario y consultas de la página.
- `LoginTest` usa esos métodos para testear un escenario de login sin preocuparse por los detalles de la UI.
- Si los IDs de elementos cambian, solo modificás el Page Object.

## Cuándo usarlo

- En pruebas automatizadas de UI (Selenium, Playwright, Cypress, Appium).
- Cuando se necesita mantener tests robustos y legibles frente a cambios frecuentes de la UI.
- Cuando se quiere aplicar principios de DRY y SRP en pruebas.

## Ventajas

- Tests más claros y expresivos.
- Menor duplicación de código de acceso a elementos.
- Centraliza el mantenimiento de cambios en la UI.

## Desventajas

- Agrega una capa extra de abstracción (pequeño overhead inicial).
- Si se abusa, los Page Objects pueden inflarse y volverse difíciles de mantener.

## Comparación

| Técnica       | Encapsula lógica de UI | Reutilizable | Uso típico         |
|-------------|------------------------|-------------|-------------------|
| Page Object | Sí                     | Sí          | Tests de UI       |
| Inline Selenium | No                  | No          | Pruebas exploratorias |
| Screenplay   | Sí (más granular)     | Sí          | Tests BDD complejos  |
