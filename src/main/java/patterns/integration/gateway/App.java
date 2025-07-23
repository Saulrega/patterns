package patterns.integration.gateway;

public class App {
    public static void main(String[] args) {
        ExternalCustomerApi api = new ExternalCustomerApi();
        CustomerGateway gateway = new CustomerGateway(api);
        CustomerService service = new CustomerService(gateway);

        service.showCustomer("CUST-001");
    }
}
