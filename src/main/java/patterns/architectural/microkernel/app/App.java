package patterns.architectural.microkernel.app;

import patterns.architectural.microkernel.core.Kernel;
import patterns.architectural.microkernel.plugins.*;

public class App {
    public static void main(String[] args) {
        Kernel kernel = new Kernel();

        kernel.registrarPlugin(new ExportarPDFPlugin());
        kernel.registrarPlugin(new ExportarExcelPlugin());

        System.out.println("\n🚀 Ejecutando plugins:");
        kernel.ejecutar("exportar_pdf");
        kernel.ejecutar("exportar_excel");
        kernel.ejecutar("no_existe");
    }
}
