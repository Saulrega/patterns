package patterns.architectural.microkernel.plugins;

import patterns.architectural.microkernel.core.Plugin;

public class ExportarPDFPlugin implements Plugin {
    public String getNombre() {
        return "exportar_pdf";
    }

    public void ejecutar() {
        System.out.println("📝 Exportando a PDF...");
    }
}
