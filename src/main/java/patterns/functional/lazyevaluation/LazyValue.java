package patterns.functional.lazyevaluation;

import java.util.function.Supplier;

public class LazyValue<T> {
    private Supplier<T> supplier;
    private T value;
    private boolean evaluated = false;

    public LazyValue(Supplier<T> supplier) {
        this.supplier = supplier;
    }

    public T get() {
        if (!evaluated) {
            value = supplier.get();
            evaluated = true;
            supplier = null; // libera referencia
        }
        return value;
    }
}
