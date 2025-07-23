package patterns.creational.registry;

import java.util.HashMap;
import java.util.Map;

public class ServiceRegistry {
    private static final Map<String, Service> services = new HashMap<>();

    public static void register(String name, Service service) {
        services.put(name, service);
    }

    public static Service get(String name) {
        Service service = services.get(name);
        if (service == null) {
            throw new IllegalArgumentException("No hay servicio registrado con el nombre: " + name);
        }
        return service;
    }

    public static void clear() {
        services.clear();
    }
}
