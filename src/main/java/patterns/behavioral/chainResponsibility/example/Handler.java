package patterns.behavioral.chainResponsibility.example;

public interface Handler {

    public Handler setNext(Handler handler);
    public void handle(String request);
}
