package patterns.behavioral.nullobject;

public class MensajeReal implements ServicioMensaje {
    private final String destinatario;

    public MensajeReal(String destinatario) {
        this.destinatario = destinatario;
    }

    @Override
    public void enviar(String mensaje) {
        System.out.println("📨 Enviando a " + destinatario + ": " + mensaje);
    }
}

