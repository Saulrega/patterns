package patterns.behavioral.subclasssandbox;

public abstract class DocumentoBase {
    public final void exportar() {
        System.out.println("Iniciando exportación...");
        exportarDocumento();  // método definido por la subclase
        System.out.println("Exportación finalizada.\n");
    }

    // Métodos reutilizables protegidos (sandbox)
    protected void validarContenido() {
        System.out.println("✅ Validando contenido...");
    }

    protected void comprimir() {
        System.out.println("📦 Comprimiendo archivo...");
    }

    protected void agregarMarcaAgua() {
        System.out.println("💧 Agregando marca de agua...");
    }

    protected void firmarDigitalmente() {
        System.out.println("✍️ Firmando digitalmente...");
    }

    // Cada subclase orquesta el uso de estos métodos
    protected abstract void exportarDocumento();
}

