package patterns.architectural.cqrs.query;

import patterns.architectural.cqrs.model.Product;

import java.util.List;

public interface ProductQuery {
    Product findById(String id);
    List<Product> findAll();
}
