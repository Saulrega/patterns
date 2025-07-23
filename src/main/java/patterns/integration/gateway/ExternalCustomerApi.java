package patterns.integration.gateway;

public class ExternalCustomerApi {
    public String getCustomerJson(String id) {
        // Simula respuesta de API externa
        return "{\"id\":\"" + id + "\", \"fullName\":\"Juan Perez\", \"email\":\"juan@example.com\"}";
    }
}
