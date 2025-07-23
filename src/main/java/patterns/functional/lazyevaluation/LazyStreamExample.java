package patterns.functional.lazyevaluation;

import java.util.stream.Stream;

public class LazyStreamExample {
    public static void main(String[] args) {
        Stream<Integer> infiniteStream = Stream.iterate(1, n -> n + 1);

        // Los números no se generan hasta que se consume el stream
        infiniteStream
                .filter(n -> n % 2 == 0)
                .limit(5)
                .forEach(System.out::println);
    }
}
