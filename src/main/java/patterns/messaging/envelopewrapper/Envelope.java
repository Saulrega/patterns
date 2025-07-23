package patterns.messaging.envelopewrapper;

import java.util.HashMap;
import java.util.Map;

public class Envelope<T> {
    private final T payload;
    private final Map<String, Object> headers = new HashMap<>();

    public Envelope(T payload) {
        this.payload = payload;
    }

    public T getPayload() {
        return payload;
    }

    public void addHeader(String key, Object value) {
        headers.put(key, value);
    }

    public Object getHeader(String key) {
        return headers.get(key);
    }

    public Map<String, Object> getHeaders() {
        return headers;
    }
}
