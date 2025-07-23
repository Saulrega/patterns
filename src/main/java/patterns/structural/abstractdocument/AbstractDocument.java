package patterns.structural.abstractdocument;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public class AbstractDocument implements Document {
    private final Map<String, Object> properties = new HashMap<>();

    public AbstractDocument(Map<String, Object> props) {
        properties.putAll(props);
    }

    public Object get(String key) {
        return properties.get(key);
    }

    public void put(String key, Object value) {
        properties.put(key, value);
    }

    public <T> T getAs(String key, Function<Object, T> converter) {
        return converter.apply(properties.get(key));
    }
}
