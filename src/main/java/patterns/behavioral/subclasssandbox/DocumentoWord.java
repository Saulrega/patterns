package patterns.behavioral.subclasssandbox;

public class DocumentoWord extends DocumentoBase {
    @Override
    protected void exportarDocumento() {
        validarContenido();
        firmarDigitalmente();
        System.out.println("📝 Documento exportado como Word.");
    }
}

