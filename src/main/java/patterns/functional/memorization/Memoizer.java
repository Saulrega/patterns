package patterns.functional.memorization;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public class Memoizer<T, R> {
    private final Map<T, R> cache = new ConcurrentHashMap<>();

    public Function<T, R> memoize(Function<T, R> fn) {
        return input -> {
            R result = cache.get(input);
            if (result == null) {
                result = fn.apply(input);
                cache.put(input, result);
            }
            return result;
        };
    }
}