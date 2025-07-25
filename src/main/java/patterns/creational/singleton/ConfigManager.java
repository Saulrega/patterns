package patterns.creational.singleton;

import java.util.HashMap;
import java.util.Map;

public enum ConfigManager {
    INSTANCE;

    private Map<String, String> config = new HashMap<>();

    public void setConfig(String key, String value) {
        config.put(key, value);
    }

    public String getConfig(String key) {
        return config.get(key);
    }

    public Map<String, String> getAllConfig() {
        return new HashMap<>(config);
    }
}

