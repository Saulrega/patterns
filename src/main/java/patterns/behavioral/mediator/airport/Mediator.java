package patterns.behavioral.mediator.airport;

public interface Mediator {

    public void requestIn(Component component);
    public void requestOff(Component component);
    public void registerComponent(Component component);
    public void sendMessage(Component sender, String message);
}
