package patterns.structural.businessdelegate;

public class App {
    public static void main(String[] args) {
        BusinessDelegate delegate = new BusinessDelegate();
        delegate.setServiceType("EJB");

        Client client = new Client(delegate);
        client.doTask();  // La UI solo ve un método simple, la lógica se delega
    }
}
