package patterns.architectural.presentationmodel.pm;

import patterns.architectural.presentationmodel.domain.Producto;

public class ProductoPM {
    private final Producto producto;
    private boolean seleccionado = false;

    public ProductoPM(Producto producto) {
        this.producto = producto;
    }

    public String getNombreFormateado() {
        return producto.getNombre().toUpperCase();
    }

    public String getPrecioFormateado() {
        return "$" + producto.getPrecio();
    }

    public void setSeleccionado(boolean seleccionado) {
        this.seleccionado = seleccionado;
    }

    public boolean isSeleccionado() {
        return seleccionado;
    }

    @Override
    public String toString() {
        return (seleccionado ? "[✓] " : "[ ] ") +
                getNombreFormateado() + " - " + getPrecioFormateado();
    }
}
