package patterns.behavioral.specification;

public class AndSpecification<T> implements Specification<T> {
    private final Specification<T> a;
    private final Specification<T> b;

    public AndSpecification(Specification<T> a, Specification<T> b) {
        this.a = a;
        this.b = b;
    }

    @Override
    public boolean esSatisfechaPor(T t) {
        return a.esSatisfechaPor(t) && b.esSatisfechaPor(t);
    }
}

