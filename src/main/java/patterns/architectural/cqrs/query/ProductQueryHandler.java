package patterns.architectural.cqrs.query;

import patterns.architectural.cqrs.model.Product;

public class ProductQueryHandler {
    private final ProductQuery query;

    public ProductQueryHandler(ProductQuery query) {
        this.query = query;
    }

    public Product getById(String id) {
        return query.findById(id);
    }

    public void getAll() {
        query.findAll().forEach(System.out::println);
    }
}
