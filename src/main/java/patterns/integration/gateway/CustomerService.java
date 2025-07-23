package patterns.integration.gateway;

public class CustomerService {
    private final CustomerGateway gateway;

    public CustomerService(CustomerGateway gateway) {
        this.gateway = gateway;
    }

    public void showCustomer(String id) {
        Customer customer = gateway.getCustomer(id);
        System.out.println("Cliente: " + customer.getName() + ", Email: " + customer.getEmail());
    }
}
