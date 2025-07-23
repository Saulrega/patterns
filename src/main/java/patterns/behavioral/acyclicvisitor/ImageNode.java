package patterns.behavioral.acyclicvisitor;

public class ImageNode implements Node {
    private final String url;

    public ImageNode(String url) {
        this.url = url;
    }

    public String getUrl() {
        return url;
    }

    @Override
    public void accept(Visitor visitor) {
        if (visitor instanceof ImageNodeVisitor v) {
            v.visit(this);
        }
    }
}

