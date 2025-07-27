package patterns.structural.bridge.notifications;

public class SMSChannel implements NotificationChannel {

    @Override
    public void sendMessage(String message) {
        System.out.println("Enviando SMS: " + message);
    }
}
