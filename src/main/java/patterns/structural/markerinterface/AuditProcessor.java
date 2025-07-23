package patterns.structural.markerinterface;

public class AuditProcessor {
    public void audit(Object obj) {
        if (obj instanceof Auditable) {
            System.out.println("Auditando: " + obj.getClass().getSimpleName());
        } else {
            System.out.println("No auditable: " + obj.getClass().getSimpleName());
        }
    }
}
