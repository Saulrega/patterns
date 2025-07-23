package patterns.behavioral.chainofresponsibility;

public class ManejadorEmail extends ManejadorBase {
    @Override
    public void manejar(String tipoMensaje, String mensaje) {
        if ("EMAIL".equalsIgnoreCase(tipoMensaje)) {
            System.out.println("📧 Enviando email: " + mensaje);
        } else {
            pasarAlSiguiente(tipoMensaje, mensaje);
        }
    }
}

