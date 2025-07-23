package patterns.architectural.microkernel.plugins;

import patterns.architectural.microkernel.core.Plugin;

public class ExportarExcelPlugin implements Plugin {
    public String getNombre() {
        return "exportar_excel";
    }

    public void ejecutar() {
        System.out.println("📊 Exportando a Excel...");
    }
}
