package patterns.structural.compositeview;

import java.util.ArrayList;
import java.util.List;

public class WebPageView implements ViewComponent {
    private final List<ViewComponent> children = new ArrayList<>();

    public void add(ViewComponent component) {
        children.add(component);
    }

    @Override
    public void render() {
        System.out.println("<html>");
        for (ViewComponent c : children) {
            c.render();
        }
        System.out.println("</html>");
    }
}
