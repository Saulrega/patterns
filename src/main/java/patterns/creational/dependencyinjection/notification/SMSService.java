package patterns.creational.dependencyinjection.notification;

public class SMSService implements MessageService {
    @Override
    public void sendMessage(String message, String recipient) {
        System.out.println("SMS enviado a " + recipient + ": " + message);
    }
}
