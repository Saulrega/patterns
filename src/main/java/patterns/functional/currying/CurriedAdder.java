package patterns.functional.currying;

import java.util.function.Function;

public class CurriedAdder {
    public static Function<Integer, Function<Integer, Integer>> add() {
        return a -> (b -> a + b);
    }
}
