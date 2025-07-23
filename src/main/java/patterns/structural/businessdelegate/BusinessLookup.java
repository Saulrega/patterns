package patterns.structural.businessdelegate;

public class BusinessLookup {
    public BusinessService getBusinessService(String serviceType) {
        // En un caso real, esto podría resolver servicios vía Spring, JNDI, etc.
        if ("EJB".equalsIgnoreCase(serviceType)) {
            return new EJBService();
        }
        throw new IllegalArgumentException("Servicio no encontrado: " + serviceType);
    }
}
