package patterns.data_access.tableinheritance;

public class App {
    public static void main(String[] args) {
        EmpleadoRepository repo = new EmpleadoRepository();

        repo.guardar(new Ingeniero(1, "Carlos", "Java"));
        repo.guardar(new Administrativo(2, "Ana", "Recursos Humanos"));
        repo.guardar(new Ingeniero(3, "Lucía", "Python"));

        System.out.println("Empleados reconstruidos desde las tablas:");
        repo.obtenerTodos().forEach(System.out::println);
    }
}

