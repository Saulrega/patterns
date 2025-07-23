package patterns.architectural.cqrs.command;

import patterns.architectural.cqrs.model.Product;

public interface ProductCommandRepository {
    void save(Product product);
}
