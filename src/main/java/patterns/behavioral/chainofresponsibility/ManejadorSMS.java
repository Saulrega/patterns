package patterns.behavioral.chainofresponsibility;

public class ManejadorSMS extends ManejadorBase {
    @Override
    public void manejar(String tipoMensaje, String mensaje) {
        if ("SMS".equalsIgnoreCase(tipoMensaje)) {
            System.out.println("📱 Enviando SMS: " + mensaje);
        } else {
            pasarAlSiguiente(tipoMensaje, mensaje);
        }
    }
}

