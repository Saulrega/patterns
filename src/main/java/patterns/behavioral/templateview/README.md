# Template View Pattern

Este patrón define una plantilla base para construir vistas, delegando a subclases la implementación de secciones variables como el contenido principal.

## ¿Por qué es funcional este ejemplo?

- `TemplateView` encapsula elementos comunes de la interfaz (`header`, `footer`).
- Las subclases (`HomeView`, `ReporteView`) personalizan el contenido sin duplicar estructura.
- Sigue el principio de abierto/cerrado: puedes añadir nuevas vistas sin tocar la base.

## Cuándo usarlo

- Aplicaciones web con diseño consistente.
- Motores de plantillas y renderizado de páginas dinámicas.
- Implementaciones basadas en MVC.

## Ventajas

- Reduce duplicación de HTML/estructura.
- Facilita el mantenimiento del diseño.
- Alta reutilización de vistas base.

## Desventajas

- Requiere planificación estructural previa.
- Subclases pueden volverse numerosas si se abusa del patrón.

## Comparación

| Enfoque              | Reutilización | Estructura común | Separación de contenido |
|----------------------|----------------|-------------------|--------------------------|
| Template View        | ✅             | ✅                | ✅                       |
| Vistas duplicadas    | ❌             | ❌                | ❌                       |
| Componentes HTML     | Medio          | ✅                | Medio                    |
