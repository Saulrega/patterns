package patterns.creational.objectpool;

import java.util.Stack;

public class ObjectPool<T extends Poolable> {
    private final Stack<T> available = new Stack<>();
    private final ObjectFactory<T> factory;

    public ObjectPool(ObjectFactory<T> factory) {
        this.factory = factory;
    }

    public T borrowObject() {
        if (available.isEmpty()) {
            return factory.create();
        }
        return available.pop();
    }

    public void returnObject(T obj) {
        obj.reset();
        available.push(obj);
    }

    public interface ObjectFactory<T> {
        T create();
    }
}
