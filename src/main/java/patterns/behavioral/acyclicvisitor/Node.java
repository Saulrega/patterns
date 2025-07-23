package patterns.behavioral.acyclicvisitor;

public interface Node {
    void accept(Visitor visitor);
}
