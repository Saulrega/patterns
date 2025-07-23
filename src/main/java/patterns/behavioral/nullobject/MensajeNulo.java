package patterns.behavioral.nullobject;

public class MensajeNulo implements ServicioMensaje {
    @Override
    public void enviar(String mensaje) {
        System.out.println("⚠️ No se envió mensaje (usuario no disponible).");
    }
}

