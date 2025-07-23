package patterns.creational.dependencyinjection.notification;

public class EmailService implements MessageService {
    @Override
    public void sendMessage(String message, String recipient) {
        System.out.println("Email enviado a " + recipient + ": " + message);
    }
}
