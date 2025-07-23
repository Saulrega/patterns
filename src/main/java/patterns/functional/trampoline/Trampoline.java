package patterns.functional.trampoline;

import java.util.function.Supplier;

public interface Trampoline<T> {
    T get();

    default boolean isComplete() {
        return true;
    }

    default Trampoline<T> next() {
        throw new UnsupportedOperationException("No hay siguiente");
    }

    default T run() {
        Trampoline<T> tramp = this;
        while (!tramp.isComplete()) {
            tramp = tramp.next();
        }
        return tramp.get();
    }

    static <T> Trampoline<T> done(final T result) {
        return new Trampoline<T>() {
            public T get() { return result; }
        };
    }

    static <T> Trampoline<T> more(final Supplier<Trampoline<T>> next) {
        return new Trampoline<T>() {
            public boolean isComplete() { return false; }
            public Trampoline<T> next() { return next.get(); }
            public T get() { throw new UnsupportedOperationException(); }
        };
    }
}
