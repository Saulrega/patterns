package patterns.functional.combinator;

public class App {
    public static void main(String[] args) {
        Validator validator = Validators.isNotEmpty()
                .and(Validators.hasMinLength(5))
                .and(Validators.containsDigit());

        String test1 = "abc123";
        String test2 = "abcd";
        String test3 = "";

        System.out.println(test1 + " valido? " + validator.validate(test1)); // true
        System.out.println(test2 + " valido? " + validator.validate(test2)); // false
        System.out.println(test3 + " valido? " + validator.validate(test3)); // false
    }
}
