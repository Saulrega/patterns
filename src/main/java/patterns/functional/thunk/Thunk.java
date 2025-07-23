package patterns.functional.thunk;

@FunctionalInterface
public interface Thunk<T> {
    T evaluate();
}
