package patterns.functional.currying;

import java.util.function.Function;

public class App {
    public static void main(String[] args) {
        Function<Integer, Function<Integer, Integer>> curriedAdd = CurriedAdder.add();
        Function<Integer, Function<Integer, Function<Integer, Integer>>> curriedMultiply = CurriedMultiplier.multiply3();

        // Paso 1: aplicamos primer argumento
        Function<Integer, Integer> add5 = curriedAdd.apply(5);

        // Paso 2: aplicamos segundo argumento
        int result = add5.apply(10);

        System.out.println("5 + 10 = " + result); // 15

        // Otra forma directa
        int result2 = curriedAdd.apply(7).apply(3);
        System.out.println("7 + 3 = " + result2); // 10


        // Multiplicación
        int result3 = curriedMultiply.apply(2).apply(3).apply(4);
        System.out.println("2 * 3 * 4 = " + result3); // 24
    }
}
