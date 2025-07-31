package patterns.behavioral.observer.example;

public class Subscriber implements Observer{

    private final String name;

    public Subscriber(String name) {
        this.name = name;
    }

    @Override
    public void notificar(String notification) {
        System.out.println(this.name + " ha sido notificado: Nuevo video " + notification);
    }
}
