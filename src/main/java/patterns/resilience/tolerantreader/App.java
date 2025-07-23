package patterns.resilience.tolerantreader;

public class App {
    public static void main(String[] args) {
        UserProcessor processor = new UserProcessor();

        // Mensaje original
        String user1 = "{\"name\": \"Juan\", \"age\": 30}";
        processor.processUserData(user1);

        // Mensaje con campo inesperado extra
        String user2 = "{\"name\": \"Lucía\", \"age\": 25, \"email\": \"lucia@example.com\", \"nuevaPropiedad\": \"valor\"}";
        processor.processUserData(user2);
    }
}
