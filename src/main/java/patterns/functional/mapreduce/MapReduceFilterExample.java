package patterns.functional.mapreduce;

import java.util.Arrays;
import java.util.List;

public class MapReduceFilterExample {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(3, 6, 2, 8, 5, 7, 1);

        // Map: dejamos pasar solo pares
        // Reduce: sumamos
        int sumOfEvens = numbers.stream()
                .filter(n -> n % 2 == 0)   // Map (filter)
                .reduce(0, Integer::sum); // Reduce

        System.out.println("Suma de pares: " + sumOfEvens);
    }
}
