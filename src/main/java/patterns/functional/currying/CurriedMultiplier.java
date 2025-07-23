package patterns.functional.currying;

import java.util.function.Function;

public class CurriedMultiplier {
    public static Function<Integer, Function<Integer, Function<Integer, Integer>>> multiply3() {
        return a -> b -> c -> a * b * c;
    }
}