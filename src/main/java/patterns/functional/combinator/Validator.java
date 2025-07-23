package patterns.functional.combinator;

@FunctionalInterface
public interface Validator {
    boolean validate(String input);

    default Validator and(Validator other) {
        return s -> this.validate(s) && other.validate(s);
    }

    default Validator or(Validator other) {
        return s -> this.validate(s) || other.validate(s);
    }

    default Validator negate() {
        return s -> !this.validate(s);
    }
}
