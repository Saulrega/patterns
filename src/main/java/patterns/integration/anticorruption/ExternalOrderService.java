package patterns.integration.anticorruption;

public class ExternalOrderService {
    public ExternalOrderDto fetchOrder(String externalId) {
        return new ExternalOrderDto(externalId, "ProductoX", 999.99, "EN_PROCESO");
    }
}
