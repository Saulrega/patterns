package patterns.structural.markerinterface;

public class App {
    public static void main(String[] args) {
        User user = new User("Micaela");
        Invoice invoice = new Invoice(1200.0);

        AuditProcessor auditor = new AuditProcessor();
        auditor.audit(user);
        auditor.audit(invoice);
    }
}
