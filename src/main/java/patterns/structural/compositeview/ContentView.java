package patterns.structural.compositeview;

public class ContentView implements ViewComponent {
    @Override
    public void render() {
        System.out.println("<main>Contenido principal</main>");
    }
}
