package patterns.functional.combinator;

public class Validators {
    public static Validator isNotEmpty() {
        return s -> s != null && !s.isEmpty();
    }

    public static Validator hasMinLength(int len) {
        return s -> s != null && s.length() >= len;
    }

    public static Validator containsDigit() {
        return s -> s != null && s.matches(".*\\d.*");
    }
}
