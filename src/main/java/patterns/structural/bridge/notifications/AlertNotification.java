package patterns.structural.bridge.notifications;

public class AlertNotification extends Notification{

    public AlertNotification(NotificationChannel channel) {
        super(channel);
    }

    @Override
    public void notify(String message) {
        System.out.println("Notificación de alerta:");
        for (NotificationChannel channel: this.channels) channel.sendMessage(message);
    }
}
