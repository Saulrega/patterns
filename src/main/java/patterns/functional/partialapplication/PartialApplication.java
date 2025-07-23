package patterns.functional.partialapplication;

import java.util.function.BiFunction;
import java.util.function.Function;

public class PartialApplication {
    public static void main(String[] args) {
        // Función general: suma dos enteros
        BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;

        // Partial Application: fijamos el primer argumento en 5
        Function<Integer, Integer> add5 = partial(add, 5);

        System.out.println("5 + 10 = " + add5.apply(10)); // 15
        System.out.println("5 + 20 = " + add5.apply(20)); // 25


        TriFunction<Integer, Integer, Integer, Integer> sum3 = (a, b, c) -> a + b + c;

        BiFunction<Integer, Integer, Integer> sum3With5 = partial3(sum3, 5);

        System.out.println("5 + 10 + 20 = " + sum3With5.apply(10, 20)); // 35
    }

    // Partial Application genérica
    public static <A, B, R> Function<B, R> partial(BiFunction<A, B, R> fn, A a) {
        return (b) -> fn.apply(a, b);
    }

    //
    public static <A, B, C, R> BiFunction<B, C, R> partial3(TriFunction<A, B, C, R> fn, A a) {
        return (b, c) -> fn.apply(a, b, c);
    }
}
