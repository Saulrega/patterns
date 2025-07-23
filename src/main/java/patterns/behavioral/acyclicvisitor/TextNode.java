package patterns.behavioral.acyclicvisitor;

public class TextNode implements Node {
    private final String texto;

    public TextNode(String texto) {
        this.texto = texto;
    }

    public String getTexto() {
        return texto;
    }

    @Override
    public void accept(Visitor visitor) {
        if (visitor instanceof TextNodeVisitor v) {
            v.visit(this);
        }
    }
}

