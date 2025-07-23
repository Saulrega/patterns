package patterns.integration.gateway;

import org.json.JSONObject;

public class CustomerGateway {
    private final ExternalCustomerApi api;

    public CustomerGateway(ExternalCustomerApi api) {
        this.api = api;
    }

    public Customer getCustomer(String id) {
        String json = api.getCustomerJson(id);
        JSONObject obj = new JSONObject(json);
        return new Customer(
                obj.getString("id"),
                obj.getString("fullName"),
                obj.getString("email")
        );
    }
}
