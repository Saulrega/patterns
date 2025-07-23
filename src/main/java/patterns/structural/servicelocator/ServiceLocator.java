package patterns.structural.servicelocator;

import java.util.HashMap;
import java.util.Map;

public class ServiceLocator {
    private static final Map<String, Service> services = new HashMap<>();

    public static void registerService(Service service) {
        services.put(service.getName(), service);
    }

    public static Service getService(String serviceName) {
        Service service = services.get(serviceName);
        if (service == null) {
            throw new RuntimeException("Servicio no encontrado: " + serviceName);
        }
        return service;
    }
}
