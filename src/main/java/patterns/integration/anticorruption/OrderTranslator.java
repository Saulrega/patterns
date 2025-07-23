package patterns.integration.anticorruption;

public class OrderTranslator {
    public Order translate(ExternalOrderDto external) {
        boolean isActive = !"CANCELADO".equals(external.getStatus());
        return new Order(
                external.getId(),
                external.getProduct(),
                external.getTotal(),
                isActive
        );
    }
}
