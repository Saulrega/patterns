package patterns.architectural.presentationmodel.app;

import patterns.architectural.presentationmodel.domain.Producto;
import patterns.architectural.presentationmodel.pm.ProductoPM;
import patterns.architectural.presentationmodel.view.ProductoView;

public class App {
    public static void main(String[] args) {
        Producto producto = new Producto("Monitor 24''", 199.99);
        ProductoPM pm = new ProductoPM(producto);
        ProductoView vista = new ProductoView();

        System.out.println("🎨 Render inicial:");
        vista.render(pm);

        System.out.println("\n✅ Seleccionado:");
        pm.setSeleccionado(true);
        vista.render(pm);
    }
}
