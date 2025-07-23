package patterns.behavioral.featuretoggle;

import java.util.HashMap;
import java.util.Map;

public class FeatureManager {
    private final Map<String, Boolean> flags = new HashMap<>();

    public void activar(String nombreFeature) {
        flags.put(nombreFeature, true);
    }

    public void desactivar(String nombreFeature) {
        flags.put(nombreFeature, false);
    }

    public boolean estaActivo(String nombreFeature) {
        return flags.getOrDefault(nombreFeature, false);
    }
}

