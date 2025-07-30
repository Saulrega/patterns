package patterns.behavioral.iterator.example;

public interface Iterator<T> {

    public T next();
    public boolean hasNext();
    public T current();
}
