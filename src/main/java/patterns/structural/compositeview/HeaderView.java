package patterns.structural.compositeview;

public class HeaderView implements ViewComponent {
    @Override
    public void render() {
        System.out.println("<header>Encabezado</header>");
    }
}
