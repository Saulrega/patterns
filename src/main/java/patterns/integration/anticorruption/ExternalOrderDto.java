package patterns.integration.anticorruption;

public class ExternalOrderDto {
    private final String id;
    private final String product;
    private final double total;
    private final String status;

    public ExternalOrderDto(String id, String product, double total, String status) {
        this.id = id;
        this.product = product;
        this.total = total;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public String getProduct() {
        return product;
    }

    public double getTotal() {
        return total;
    }

    public String getStatus() {
        return status;
    }
}
