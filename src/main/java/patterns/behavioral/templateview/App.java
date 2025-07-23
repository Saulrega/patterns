package patterns.behavioral.templateview;

public class App {
    public static void main(String[] args) {
        System.out.println("=== Página de Inicio ===");
        TemplateView home = new HomeView();
        home.render();

        System.out.println("\n=== Página de Reporte ===");
        TemplateView reporte = new ReporteView();
        reporte.render();
    }
}

