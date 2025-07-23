package patterns.functional.memorization;

import java.util.function.Function;

public class Fibonacci {
    private Function<Integer, Integer> fib;

    public Fibonacci() {
        Memoizer<Integer, Integer> memoizer = new Memoizer<>();
        fib = memoizer.memoize(n -> {
            if (n <= 1) return n;
            return fib.apply(n - 1) + fib.apply(n - 2);
        });
    }

    public int compute(int n) {
        return fib.apply(n);
    }
}
