package patterns.functional.monad;

import java.util.function.Function;

public class Monad<T> {
    private final T value;

    private Monad(T value) {
        this.value = value;
    }

    public static <T> Monad<T> of(T value) {
        return new Monad<>(value);
    }

    public <U> Monad<U> map(Function<T, U> mapper) {
        return new Monad<>(mapper.apply(value));
    }

    public <U> Monad<U> flatMap(Function<T, Monad<U>> mapper) {
        return mapper.apply(value);
    }

    public T get() {
        return value;
    }
}
