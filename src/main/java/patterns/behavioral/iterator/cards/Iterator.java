package patterns.behavioral.iterator.cards;

public interface Iterator <T>{
    public T next();
    public boolean hasNext();
    public T current();
}
