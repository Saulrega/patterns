package patterns.behavioral.acyclicvisitor;

public interface ImageNodeVisitor extends Visitor {
    void visit(ImageNode imageNode);
}
