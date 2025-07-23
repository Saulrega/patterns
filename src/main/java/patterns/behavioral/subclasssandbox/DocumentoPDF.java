package patterns.behavioral.subclasssandbox;

public class DocumentoPDF extends DocumentoBase {
    @Override
    protected void exportarDocumento() {
        validarContenido();
        agregarMarcaAgua();
        comprimir();
        firmarDigitalmente();
        System.out.println("📄 Documento exportado como PDF.");
    }
}

