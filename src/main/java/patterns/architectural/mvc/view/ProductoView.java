package patterns.architectural.mvc.view;

import patterns.architectural.mvc.model.Producto;

public class ProductoView {
    public void mostrarProducto(Producto producto) {
        System.out.println("📦 Producto:");
        System.out.println("Nombre: " + producto.getNombre());
        System.out.println("Precio: $" + producto.getPrecio());
    }
}
