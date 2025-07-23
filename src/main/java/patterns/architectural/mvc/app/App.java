package patterns.architectural.mvc.app;

import patterns.architectural.mvc.controller.ProductoController;
import patterns.architectural.mvc.model.Producto;
import patterns.architectural.mvc.view.ProductoView;

public class App {
    public static void main(String[] args) {
        Producto producto = new Producto("Mouse", 29.99);
        ProductoView vista = new ProductoView();
        ProductoController controlador = new ProductoController(producto, vista);

        controlador.mostrarVista();

        controlador.actualizarNombre("Mouse Gamer RGB");
        controlador.actualizarPrecio(49.99);

        System.out.println("\n🔄 Producto actualizado:");
        controlador.mostrarVista();
    }
}
