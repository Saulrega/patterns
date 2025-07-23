package patterns.architectural.eventdriven.core;

public interface EventHandler<T extends Event> {
    void handle(T event);
}
