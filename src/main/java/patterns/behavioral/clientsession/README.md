# Client Session Pattern

El patrón Client Session mantiene el **estado del cliente durante múltiples operaciones**, agrupándolas bajo un mismo contexto de autenticación y control transaccional.

## ¿Por qué es funcional este ejemplo?

- Se crea una sesión asociada al cliente.
- Se requiere autenticación previa para realizar acciones.
- El estado (saldo) se conserva durante toda la sesión.

## Cuándo usarlo

- En aplicaciones bancarias, tiendas online o formularios por pasos.
- Cuando hay que mantener identidad y permisos del usuario en el tiempo.
- Cuando se necesita controlar la sesión desde backend sin estado compartido.

## Ventajas

- Centraliza el control de estado y permisos.
- Permite auditar y monitorear sesiones.
- Agrupa lógica bajo una transacción de usuario.

## Desventajas

- Puede generar complejidad si no se gestiona bien el ciclo de vida.
- Puede requerir sincronización en sistemas concurrentes o distribuidos.

## Comparación

| Enfoque               | Control de estado | Autenticación incluida | Persistencia en memoria |
|------------------------|-------------------|--------------------------|--------------------------|
| Client Session         | ✅                | ✅                       | ✅                      |
| Stateless (REST)       | ❌                | ❌                       | ❌                      |
| State Pattern          | ✅ (por objeto)   | ❌                       | ✅                      |
