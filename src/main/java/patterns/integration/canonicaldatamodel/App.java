package patterns.integration.canonicaldatamodel;

public class App {
    public static void main(String[] args) {
        CustomerSystemA sysA = new CustomerSystemA();
        CustomerSystemB sysB = new CustomerSystemB();
        TranslatorA transA = new TranslatorA();
        TranslatorB transB = new TranslatorB();

        IntegrationService service = new IntegrationService(sysA, sysB, transA, transB);
        service.unifyData("CUST-001");
    }
}
