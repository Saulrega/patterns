package patterns.structural.abstractdocument;

import java.util.Map;
import java.util.function.Function;

public interface Document {
    Object get(String key);
    void put(String key, Object value);
    <T> T getAs(String key, Function<Object, T> converter);
}
