package patterns.behavioral.specification;

public class NotSpecification<T> implements Specification<T> {
    private final Specification<T> spec;

    public NotSpecification(Specification<T> spec) {
        this.spec = spec;
    }

    @Override
    public boolean esSatisfechaPor(T t) {
        return !spec.esSatisfechaPor(t);
    }
}

