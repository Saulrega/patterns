package patterns.integration.canonicaldatamodel;

public class IntegrationService {
    private final CustomerSystemA systemA;
    private final CustomerSystemB systemB;
    private final TranslatorA translatorA;
    private final TranslatorB translatorB;

    public IntegrationService(CustomerSystemA a, CustomerSystemB b, TranslatorA ta, TranslatorB tb) {
        this.systemA = a;
        this.systemB = b;
        this.translatorA = ta;
        this.translatorB = tb;
    }

    public void unifyData(String id) {
        CanonicalCustomer customerA = translatorA.toCanonical(systemA.fetchCustomerJson(id));
        CanonicalCustomer customerB = translatorB.toCanonical(systemB.fetchCustomerXml(id));

        System.out.println("De Sistema A -> " + customerA.getFullName() + ", " + customerA.getEmail());
        System.out.println("De Sistema B -> " + customerB.getFullName() + ", " + customerB.getEmail());
    }
}
