package patterns.architectural.mvc.controller;

import patterns.architectural.mvc.model.Producto;
import patterns.architectural.mvc.view.ProductoView;

public class ProductoController {
    private final Producto model;
    private final ProductoView view;

    public ProductoController(Producto model, ProductoView view) {
        this.model = model;
        this.view = view;
    }

    public void actualizarNombre(String nombre) {
        model.setNombre(nombre);
    }

    public void actualizarPrecio(double precio) {
        model.setPrecio(precio);
    }

    public void mostrarVista() {
        view.mostrarProducto(model);
    }
}
