package patterns.behavioral.templateview;

public abstract class TemplateView {
    public final void render() {
        renderCabecera();
        renderContenido();
        renderPie();
    }

    protected void renderCabecera() {
        System.out.println("<header>");
        System.out.println("  <h1>Mi Aplicación Web</h1>");
        System.out.println("</header>");
    }

    protected abstract void renderContenido();

    protected void renderPie() {
        System.out.println("<footer>");
        System.out.println("  <p>© 2025 Todos los derechos reservados</p>");
        System.out.println("</footer>");
    }
}
