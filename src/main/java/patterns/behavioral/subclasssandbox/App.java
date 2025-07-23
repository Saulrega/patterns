package patterns.behavioral.subclasssandbox;

public class App {
    public static void main(String[] args) {
        DocumentoBase pdf = new DocumentoPDF();
        DocumentoBase word = new DocumentoWord();

        pdf.exportar();
        word.exportar();
    }
}
