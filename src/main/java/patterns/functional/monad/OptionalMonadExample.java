package patterns.functional.monad;

import java.util.Optional;

public class OptionalMonadExample {
    public static void main(String[] args) {
        Optional<String> input = Optional.of("hola mundo");

        // map: transforma valor dentro del contexto Optional
        Optional<Integer> length = input.map(String::length);

        length.ifPresent(len -> System.out.println("Longitud: " + len));

        // encadenamos múltiples map/flatMap
        Optional<Integer> processed = input
                .map(String::toUpperCase)
                .map(String::length)
                .filter(len -> len > 5);

        System.out.println("Procesado: " + processed.orElse(0));
    }
}
