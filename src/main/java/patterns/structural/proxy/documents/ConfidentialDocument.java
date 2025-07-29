package patterns.structural.proxy.documents;

public class ConfidentialDocument implements Document{

    private String content;

    public ConfidentialDocument(String content) {
        this.content = content;
    }

    @Override
    public void displayContent(User user) {
        System.out.println("Contenido del documento: " + this.content);
    }
}
