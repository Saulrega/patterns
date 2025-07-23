package patterns.behavioral.templateview;

public class ReporteView extends TemplateView {
    @Override
    protected void renderContenido() {
        System.out.println("<main>");
        System.out.println("  <h2>Reporte de ventas</h2>");
        System.out.println("  <p>Se vendieron 150 unidades en marzo.</p>");
        System.out.println("</main>");
    }
}

