package patterns.architectural.cqrs.command;

import patterns.architectural.cqrs.model.Product;

public class ProductCommandHandler {
    private final ProductCommandRepository repository;

    public ProductCommandHandler(ProductCommandRepository repository) {
        this.repository = repository;
    }

    public void handle(CreateProductCommand command) {
        Product product = new Product(command.id, command.nombre, command.precio);
        repository.save(product);
        System.out.println("Producto creado: " + product);
    }
}
