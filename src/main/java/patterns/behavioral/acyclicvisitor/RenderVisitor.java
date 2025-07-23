package patterns.behavioral.acyclicvisitor;

public class RenderVisitor implements TextNodeVisitor, ImageNodeVisitor {

    @Override
    public void visit(TextNode textNode) {
        System.out.println("Renderizando texto: " + textNode.getTexto());
    }

    @Override
    public void visit(ImageNode imageNode) {
        System.out.println("Renderizando imagen desde: " + imageNode.getUrl());
    }
}

