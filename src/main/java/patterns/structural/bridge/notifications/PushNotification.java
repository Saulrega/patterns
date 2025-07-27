package patterns.structural.bridge.notifications;

public class PushNotification extends Notification{

    public PushNotification(NotificationChannel channel) {
        super(channel);
    }

    @Override
    public void notify(String message) {
        System.out.println("Notificación de Push:");
        for (NotificationChannel channel: this.channels) channel.sendMessage(message);
    }
}
