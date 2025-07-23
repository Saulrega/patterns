# 📘 Patrones de Acceso a Datos en Java

Este repositorio contiene una colección completa de ejemplos **implementados en Java** para los principales **patrones arquitectónicos de acceso a datos**. Cada patrón está contenido en su propio paquete con:

- Código fuente funcional
- Archivo `README.md` explicativo
- Casos de uso representativos

---

## 🧠 ¿Por qué este repositorio?

Los patrones de acceso a datos son fundamentales para:

- Organizar y escalar proyectos correctamente
- Separar responsabilidades entre capas
- Asegurar integridad y eficiencia en el manejo de la información
- Comprender cómo frameworks como Hibernate, JPA, Laravel, Rails o Doctrine estructuran sus modelos

---

## 📂 Índice de Patrones

| Patrón                                              | Descripción breve                                                                         |
|-----------------------------------------------------|-------------------------------------------------------------------------------------------|
| [Active Record](./activerecord)                     | Cada objeto representa una fila con lógica de persistencia incluida                       |
| [Repository](./repository)                          | Colección orientada al dominio, desacopla lógica de negocio y persistencia                |
| [Row Data Gateway](./rowdatagateway)                | Cada objeto representa una fila con operaciones básicas (sin lógica de negocio)           |
| [Table Data Gateway](./tabledatagateway)            | Una clase representa toda una tabla, con métodos para CRUD                                |
| [Table Module](./tablemodule)                       | Lógica centrada en una tabla entera, sin objetos por fila                                 |
| [Transaction Script](./transactionscript)           | Cada caso de uso es un script transaccional autocontenido                                 |
| [Unit of Work](./unitofwork)                        | Agrupa y coordina operaciones sobre múltiples objetos en una sola transacción lógica      |
| [Version Number (Optimistic Locking)](./versionnumber) | Detecta conflictos de escritura usando versiones                                          |
| [Optimistic Offline Lock](./optimisticofflinelock)  | Verificación de concurrencia distribuida antes de actualizar                              |
| [Serialized Entity](./serializedentity)             | Persistencia de objetos completos como JSON/XML en archivos                               |
| [Serialized LOB](./serializedlob)                   | Guardado de objetos serializados en columnas tipo `TEXT` o `BLOB`                         |
| [Sharding](./sharding)                              | Distribución de datos entre múltiples bases (escalabilidad horizontal)                    |
| [Single Table Inheritance](./singletableinheritance) | Una sola tabla para jerarquía de clases, con columna discriminadora                       |
| [Table Inheritance](./tableinheritance)             | Una tabla por clase, con claves foráneas para reconstruir objetos heredados               |
| [Metadata Mapping](./metadataMapping)               | Mapea atributos de clases a su referencia en base (columna) evitando acoplamiento fuerte. |

---

## ⚙️ Cómo ejecutar

Este proyecto está hecho en Java y puede ejecutarse desde tu IDE o línea de comandos.

### Requisitos

- Java 17+
- Maven (opcional si lo integras a un `pom.xml` general)

Cada patrón tiene su propio `App.java` como punto de entrada. Puedes correrlos individualmente como aplicaciones Java estándar.

---

## 🧑‍💻 Uso sugerido

- Como referencia arquitectónica para proyectos nuevos
- Como material de aprendizaje para comprender buenas prácticas

---
