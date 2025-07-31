package patterns.behavioral.mediator.airport;

public interface Component {

    public String getId();
    public void receiveMessage(Component sender, String message);
    public void requestIn();
    public void requestOff();
}
