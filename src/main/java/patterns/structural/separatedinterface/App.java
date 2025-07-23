package patterns.structural.separatedinterface;

public class App {
    public static void main(String[] args) {
        // El cliente solo conoce la interfaz
        EmailService service = new SmtpEmailService();
        service.sendEmail("cliente@mail.com", "Bienvenido", "Gracias por registrarte!");
    }
}
