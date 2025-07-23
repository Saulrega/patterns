package patterns.structural.separatedinterface;

public class SmtpEmailService implements EmailService {
    @Override
    public void sendEmail(String to, String subject, String body) {
        // Simulación de envío real
        System.out.println("Enviando email a " + to);
        System.out.println("Asunto: " + subject);
        System.out.println("Cuerpo: " + body);
    }
}
