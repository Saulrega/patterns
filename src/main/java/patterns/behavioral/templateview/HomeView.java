package patterns.behavioral.templateview;

public class HomeView extends TemplateView {
    @Override
    protected void renderContenido() {
        System.out.println("<main>");
        System.out.println("  <p>Bienvenido al sitio web principal.</p>");
        System.out.println("</main>");
    }
}

