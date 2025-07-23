package patterns.resource_management.raii;

import java.io.IOException;

public class App {
    public static void main(String[] args) throws Exception {
        FileProcessor processor = new FileProcessor("data.txt");

        try {
            processor.process();
        } catch (Exception e) {
            e.printStackTrace();
        }

        try (var ignored = new Puerta()) {
            System.out.println("Entrando.");
        }

        try (var ignored = new Cofre()) {
            System.out.println("Buscando");
        }
    }
}
