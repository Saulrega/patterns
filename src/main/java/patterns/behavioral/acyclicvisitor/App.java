package patterns.behavioral.acyclicvisitor;

import java.util.List;

public class App {
    public static void main(String[] args) {
        List<Node> documento = List.of(
                new TextNode("¡Hola mundo!"),
                new ImageNode("https://example.com/image.png"),
                new TextNode("Fin del documento.")
        );

        Visitor renderizador = new RenderVisitor();

        documento.forEach(n -> n.accept(renderizador));
    }
}

