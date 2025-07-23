package patterns.structural.extensionobjects;

import java.util.HashMap;
import java.util.Map;

public abstract class Entity {
    private final Map<Class<? extends Extension>, Extension> extensions = new HashMap<>();

    public <T extends Extension> void addExtension(Class<T> type, T extension) {
        extensions.put(type, extension);
    }

    public <T extends Extension> T getExtension(Class<T> type) {
        return type.cast(extensions.get(type));
    }
}
