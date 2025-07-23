package patterns.integration.anticorruption;

public class OrderService {
    private final ExternalOrderService external;
    private final OrderTranslator translator;

    public OrderService(ExternalOrderService external, OrderTranslator translator) {
        this.external = external;
        this.translator = translator;
    }

    public Order getOrder(String externalId) {
        ExternalOrderDto externalDto = external.fetchOrder(externalId);
        return translator.translate(externalDto);
    }
}
