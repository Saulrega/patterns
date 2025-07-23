package patterns.behavioral.chainofresponsibility;

public class ManejadorPush extends ManejadorBase {
    @Override
    public void manejar(String tipoMensaje, String mensaje) {
        if ("PUSH".equalsIgnoreCase(tipoMensaje)) {
            System.out.println("🔔 Enviando notificación push: " + mensaje);
        } else {
            pasarAlSiguiente(tipoMensaje, mensaje);
        }
    }
}

