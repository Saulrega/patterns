package patterns.architectural.microfrontends.modules;

import patterns.architectural.microfrontends.core.MicroFrontend;

public class ProductosMF implements MicroFrontend {
    public String getNombre() {
        return "productos";
    }

    public void render() {
        System.out.println("🛒 Componente Productos: Lista de productos");
    }
}
