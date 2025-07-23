package patterns.behavioral.notification;

public class ValidadorCliente {
    public Notificacion validar(Cliente cliente) {
        Notificacion notificacion = new Notificacion();

        if (cliente.getNombre() == null || cliente.getNombre().isBlank()) {
            notificacion.agregarError("El nombre no puede estar vacío.");
        }

        if (cliente.getEmail() == null || !cliente.getEmail().contains("@")) {
            notificacion.agregarError("El email es inválido.");
        }

        if (cliente.getEdad() < 18) {
            notificacion.agregarError("El cliente debe ser mayor de edad.");
        }

        return notificacion;
    }
}

