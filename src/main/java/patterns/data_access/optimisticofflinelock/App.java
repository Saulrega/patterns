package patterns.data_access.optimisticofflinelock;

public class App {
    public static void main(String[] args) {
        ProductoRepository repo = new ProductoRepository();

        // Usuario 1 obtiene el producto
        Producto usuario1 = repo.obtenerPorId(1);
        System.out.println("Usuario 1 ve: " + usuario1);

        // Usuario 2 también lo obtiene
        Producto usuario2 = repo.obtenerPorId(1);
        System.out.println("Usuario 2 ve: " + usuario2);

        // Usuario 1 actualiza
        usuario1.setStock(usuario1.getStock() - 1);
        repo.actualizarProducto(usuario1);

        // Usuario 2 intenta actualizar con versión vieja
        try {
            usuario2.setStock(usuario2.getStock() - 1);
            repo.actualizarProducto(usuario2);
        } catch (RuntimeException ex) {
            System.out.println("Conflicto detectado: " + ex.getMessage());
        }
    }
}
