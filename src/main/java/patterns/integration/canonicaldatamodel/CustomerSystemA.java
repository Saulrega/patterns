package patterns.integration.canonicaldatamodel;

public class CustomerSystemA {
    public String fetchCustomerJson(String id) {
        return "{\"customerId\":\"" + id + "\",\"name\":\"Juan Perez\",\"mail\":\"juan@example.com\"}";
    }
}
