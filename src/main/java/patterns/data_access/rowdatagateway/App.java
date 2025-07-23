package patterns.data_access.rowdatagateway;

public class App {
    public static void main(String[] args) {
        ClienteGateway c1 = ClienteStore.crear("Ana");
        ClienteGateway c2 = ClienteStore.crear("Luis");

        System.out.println("Todos los clientes:");
        ClienteStore.findAll().forEach(System.out::println);

        System.out.println("\nModificando nombre de Ana...");
        c1.setNombre("Ana María");
        c1.guardar();

        System.out.println("\nDespués de actualizar:");
        ClienteStore.findAll().forEach(System.out::println);

        System.out.println("\nEliminando a Luis...");
        c2.eliminar();

        System.out.println("\nClientes restantes:");
        ClienteStore.findAll().forEach(System.out::println);
    }
}

