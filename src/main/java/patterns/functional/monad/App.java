package patterns.functional.monad;

public class App {
    public static void main(String[] args) {
        Monad<Integer> result = Monad.of("hola mundo")
                .map(String::toUpperCase)
                .map(String::length)
                .flatMap(len -> Monad.of(len * 2));

        System.out.println("Resultado final: " + result.get()); // 20
    }
}
