package patterns.data_access.transactionscript;

public class App {
    public static void main(String[] args) {
        ClienteRepository repo = new ClienteRepository();
        ProcesarRegistroCliente servicio = new ProcesarRegistroCliente(repo);

        servicio.ejecutar("Lucía");
        servicio.ejecutar("Pedro");

        System.out.println("Clientes en sistema:");
        repo.obtenerTodos().forEach(System.out::println);
    }
}
