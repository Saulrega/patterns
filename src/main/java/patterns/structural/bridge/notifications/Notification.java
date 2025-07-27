package patterns.structural.bridge.notifications;

import java.util.ArrayList;

abstract class Notification {

    protected ArrayList<NotificationChannel> channels = new ArrayList<>();

    public Notification(NotificationChannel channel) {
        this.channels.add(channel);
    }

    abstract void notify(String message);

    public void addChannel(NotificationChannel channel) {
        this.channels.add(channel);
    }
}
