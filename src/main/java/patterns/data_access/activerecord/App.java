package patterns.data_access.activerecord;

public class App {
    public static void main(String[] args) {
        Cliente c1 = new Cliente("Ana", "ana@email.com");
        Cliente c2 = new Cliente("Luis", "luis@email.com");

        c1.save();
        c2.save();

        System.out.println("Todos los clientes:");
        Cliente.findAll().values().forEach(System.out::println);

        System.out.println("Buscando cliente con ID 1: " + Cliente.findById(1));

        c1.delete();

        System.out.println("Después de eliminar:");
        Cliente.findAll().values().forEach(System.out::println);
    }
}

