package patterns.architectural.cqrs.app;

import patterns.architectural.cqrs.command.*;
import patterns.architectural.cqrs.query.*;

public class App {
    public static void main(String[] args) {
        InMemoryProductRepository repo = new InMemoryProductRepository();

        ProductCommandHandler commandHandler = new ProductCommandHandler(repo);
        ProductQueryHandler queryHandler = new ProductQueryHandler(repo);

        commandHandler.handle(new CreateProductCommand("1", "Mouse", 25.5));
        commandHandler.handle(new CreateProductCommand("2", "Teclado", 45.0));

        System.out.println("\nObteniendo todos los productos:");
        queryHandler.getAll();

        System.out.println("\nObteniendo producto por ID:");
        System.out.println(queryHandler.getById("1"));
    }
}
