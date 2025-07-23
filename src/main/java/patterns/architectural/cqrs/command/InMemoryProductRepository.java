package patterns.architectural.cqrs.command;

import patterns.architectural.cqrs.model.Product;
import patterns.architectural.cqrs.query.ProductQuery;

import java.util.*;

public class InMemoryProductRepository implements ProductCommandRepository, ProductQuery {
    private final Map<String, Product> db = new HashMap<>();

    @Override
    public void save(Product product) {
        db.put(product.getId(), product);
    }

    @Override
    public Product findById(String id) {
        return db.get(id);
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(db.values());
    }
}
