package patterns.performance_optimization.caching;

import java.util.HashMap;
import java.util.Map;

public class CachingProxy {
    private final ExpensiveService service;
    private final Map<String, String> cache = new HashMap<>();

    public CachingProxy(ExpensiveService service) {
        this.service = service;
    }

    public String computeData(String param) {
        if (cache.containsKey(param)) {
            System.out.println("Obteniendo de cache para: " + param);
            return cache.get(param);
        }

        System.out.println("Llamando servicio costoso para: " + param);
        String result = service.computeData(param);
        cache.put(param, result);
        return result;
    }
}
