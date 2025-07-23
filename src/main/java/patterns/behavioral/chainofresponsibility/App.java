package patterns.behavioral.chainofresponsibility;

public class App {
    public static void main(String[] args) {
        Manejador email = new ManejadorEmail();
        Manejador sms = new ManejadorSMS();
        Manejador push = new ManejadorPush();

        email.establecerSiguiente(sms);
        sms.establecerSiguiente(push);

        Manejador manejadorPrincipal = email;

        manejadorPrincipal.manejar("EMAIL", "Hola desde el email");
        manejadorPrincipal.manejar("SMS", "Código de verificación");
        manejadorPrincipal.manejar("PUSH", "¡Tienes una nueva actividad!");
        manejadorPrincipal.manejar("WHATSAPP", "Esto no será manejado");
    }
}

