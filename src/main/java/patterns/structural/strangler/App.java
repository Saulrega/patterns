package patterns.structural.strangler;

public class App {
    public static void main(String[] args) {
        ApiFacade facade = new ApiFacade();

        System.out.println(facade.getUser(500));   // Legacy
        System.out.println(facade.getUser(1500));  // Nuevo
    }
}
