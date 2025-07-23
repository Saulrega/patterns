package patterns.behavioral.specification;

public interface Specification<T> {
    boolean esSatisfechaPor(T t);

    default Specification<T> and(Specification<T> otra) {
        return new AndSpecification<>(this, otra);
    }

    default Specification<T> or(Specification<T> otra) {
        return new OrSpecification<>(this, otra);
    }

    default Specification<T> not() {
        return new NotSpecification<>(this);
    }
}

