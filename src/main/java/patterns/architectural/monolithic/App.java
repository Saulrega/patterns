package patterns.architectural.monolithic;

import java.util.*;

public class App {
    private static final Map<String, String> productos = new HashMap<>();

    public static void main(String[] args) {
        System.out.println("🛒 Bienvenido a la App Monolítica de Productos");

        agregarProducto("1", "Teclado");
        agregarProducto("2", "Mouse");

        listarProductos();

        borrarProducto("1");

        System.out.println("\n📦 Después de eliminar:");
        listarProductos();
    }

    public static void agregarProducto(String id, String nombre) {
        productos.put(id, nombre);
        System.out.println("✅ Producto agregado: " + nombre);
    }

    public static void listarProductos() {
        System.out.println("\n📋 Lista de productos:");
        productos.forEach((id, nombre) ->
                System.out.println("- [" + id + "] " + nombre)
        );
    }

    public static void borrarProducto(String id) {
        String nombre = productos.remove(id);
        System.out.println("❌ Producto eliminado: " + nombre);
    }
}
