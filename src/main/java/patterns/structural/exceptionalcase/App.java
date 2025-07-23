package patterns.structural.exceptionalcase;

public class App {
    public static void main(String[] args) {
        UserService service = new UserService();
        service.addUser(new User(1, "Lucía"));

        try {
            User user = service.getUserById(2); // Esto lanza excepción
            System.out.println("Usuario: " + user.getName());
        } catch (UserNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }

        User user2 = service.getUserById(1); // Flujo normal
        System.out.println("Usuario: " + user2.getName());
    }
}
