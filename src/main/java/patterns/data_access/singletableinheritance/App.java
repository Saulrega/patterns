package patterns.data_access.singletableinheritance;

public class App {
    public static void main(String[] args) {
        EmpleadoRepository repo = new EmpleadoRepository();

        repo.guardar(new Ingeniero(1, "Carlos", "Java"));
        repo.guardar(new Administrativo(2, "Ana", "Finanzas"));
        repo.guardar(new Ingeniero(3, "Lucía", "Python"));

        System.out.println("Todos los empleados:");
        repo.obtenerTodos().forEach(System.out::println);

        System.out.println("\nSolo ingenieros:");
        repo.obtenerPorTipo("INGENIERO").forEach(System.out::println);
    }
}

