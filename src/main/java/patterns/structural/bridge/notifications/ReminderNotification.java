package patterns.structural.bridge.notifications;

public class ReminderNotification extends Notification {

    public ReminderNotification(NotificationChannel channel) {
        super(channel);
    }

    @Override
    public void notify(String message) {
        System.out.println("Notificación de Recordatorio:");
        for (NotificationChannel channel: this.channels) channel.sendMessage(message);
    }
}
