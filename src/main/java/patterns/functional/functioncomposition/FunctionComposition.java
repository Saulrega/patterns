package patterns.functional.functioncomposition;

import java.util.function.Function;

public class FunctionComposition {
    public static void main(String[] args) {
        Function<Integer, Integer> multiplyBy2 = x -> x * 2;
        Function<Integer, Integer> add10 = x -> x + 10;

        // Composición: primero multiplyBy2, luego add10
        Function<Integer, Integer> composed = multiplyBy2.andThen(add10);

        int result = composed.apply(5); // (5 * 2) + 10 = 20
        System.out.println("Resultado de composición: " + result);

        // Otra composición: primero add10, luego multiplyBy2
        Function<Integer, Integer> composed2 = add10.andThen(multiplyBy2);
        int result2 = composed2.apply(5); // (5 + 10) * 2 = 30
        System.out.println("Resultado de composición inversa: " + result2);

        // Composición usando compose (opuesto a andThen)
        Function<Integer, Integer> composed3 = add10.compose(multiplyBy2);
        int result3 = composed3.apply(5); // add10(multiplyBy2(5)) = add10(10) = 20
        System.out.println("Resultado con compose: " + result3);
    }
}
