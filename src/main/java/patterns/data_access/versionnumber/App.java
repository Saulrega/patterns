package patterns.data_access.versionnumber;

public class App {
    public static void main(String[] args) {
        ProductoRepository repo = new ProductoRepository();
        Producto original = new Producto(1, "Laptop", 1);
        repo.insertar(original);

        Producto proceso1 = repo.obtenerPorId(1);
        Producto proceso2 = repo.obtenerPorId(1);

        proceso1.setNombre("Laptop Gamer");
        repo.actualizar(proceso1); // ✅ OK

        proceso2.setNombre("Laptop de Oficina");
        try {
            repo.actualizar(proceso2); // ❌ Conflicto de versión
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Estado final:");
        System.out.println(repo.obtenerPorId(1));
    }
}

