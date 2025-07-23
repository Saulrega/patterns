# Domain Model Pattern

El patrón Domain Model representa el núcleo del negocio a través de modelos ricos en comportamiento y estado, encapsulando lógica que expresa las reglas del dominio.

## ¿Por qué es funcional este ejemplo?

- `BankAccount` encapsula comportamiento y estado del dominio bancario.
- `TransferService` modela un caso de uso, respetando reglas del negocio.
- El sistema no depende de frameworks ni persistencia externa.

## Cuándo usarlo

- Cuando tu dominio tiene lógica compleja que merece estar encapsulada.
- Cuando se sigue DDD, arquitectura hexagonal o limpia.
- Cuando se quiere un sistema mantenible y con reglas bien expresadas.

## Ventajas

- Alta cohesión y encapsulamiento de reglas del negocio.
- Testeable, extensible y desacoplado.
- Ideal para sistemas complejos y críticos.

## Desventajas

- Requiere diseño y disciplina (más abstracto que CRUD).
- Puede necesitar más infraestructura (DAOs, Repositories, etc.).

## Comparación

| Técnica        | Lógica de negocio | Independencia | Testeabilidad | Uso típico              |
|----------------|--------------------|---------------|----------------|--------------------------|
| Domain Model   | Alta               | Sí            | Alta           | Sistemas ricos en reglas |
| Active Record  | Baja               | No            | Media          | CRUD simple              |
| Transaction Script | Baja           | Alta          | Media          | Apps pequeñas o scripts  |
