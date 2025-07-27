package patterns.structural.bridge.notifications;

public class PushNotificationChannel implements NotificationChannel {

    @Override
    public void sendMessage(String message) {
        System.out.println("Enviando Push: " + message);
    }
}
