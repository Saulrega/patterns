package patterns.data_access.repository;

public class App {
    public static void main(String[] args) {
        ClienteRepository repo = new InMemoryClienteRepository();

        Cliente cliente1 = new Cliente(1, "Ana");
        Cliente cliente2 = new Cliente(2, "Luis");

        repo.guardar(cliente1);
        repo.guardar(cliente2);

        repo.obtenerTodos().forEach(System.out::println);

        System.out.println("Buscando cliente 1: " + repo.obtenerPorId(1).orElse(null));

        repo.eliminar(2);

        System.out.println("Después de eliminar cliente 2:");
        repo.obtenerTodos().forEach(System.out::println);
    }
}

