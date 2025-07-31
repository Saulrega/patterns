package patterns.behavioral.observer.weather;

import java.util.ArrayList;
import java.util.List;

public class EventManager {

    private final List<Observer> listeners = new ArrayList<>();

    public EventManager() {
    }

    public void subscribe(Observer listener) {
        this.listeners.add(listener);
    }

    public void unsubscribe(Observer listener) {
        this.listeners.remove(listener);
    }

    public void notifyListeners(String notification){
        this.listeners.forEach(lis -> lis.update(notification));
    }
}
