package patterns.behavioral.notification;

public class App {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("", "correo_invalido", 15);
        ValidadorCliente validador = new ValidadorCliente();
        Notificacion notificacion = validador.validar(cliente);

        if (notificacion.tieneErrores()) {
            System.out.println("❌ Errores encontrados:");
            notificacion.imprimirErrores();
        } else {
            System.out.println("✅ Cliente válido, se puede procesar.");
        }
    }
}

