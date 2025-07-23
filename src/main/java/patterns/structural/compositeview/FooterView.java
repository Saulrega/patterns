package patterns.structural.compositeview;

public class FooterView implements ViewComponent {
    @Override
    public void render() {
        System.out.println("<footer>Pie de página</footer>");
    }
}
