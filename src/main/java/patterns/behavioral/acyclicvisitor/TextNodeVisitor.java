package patterns.behavioral.acyclicvisitor;

public interface TextNodeVisitor extends Visitor {
    void visit(TextNode textNode);
}
