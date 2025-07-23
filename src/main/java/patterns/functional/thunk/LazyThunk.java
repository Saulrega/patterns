package patterns.functional.thunk;

public class LazyThunk<T> {
    private Thunk<T> thunk;
    private T value;
    private boolean evaluated = false;

    public LazyThunk(Thunk<T> thunk) {
        this.thunk = thunk;
    }

    public T get() {
        if (!evaluated) {
            value = thunk.evaluate();
            evaluated = true;
            thunk = null; // libera referencia
        }
        return value;
    }
}
