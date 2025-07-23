package patterns.structural.extensionobjects;

public class App {
    public static void main(String[] args) {
        Human human = new Human("Lucía");

        human.addExtension(GreeterExtension.class, () -> {
            System.out.println("¡Hola! Soy " + human.getName());
        });

        GreeterExtension greeter = human.getExtension(GreeterExtension.class);
        if (greeter != null) {
            greeter.greet();
        }
    }
}
