package patterns.data_access.tabledatagateway;

public class App {
    public static void main(String[] args) {
        ClienteGateway gateway = new ClienteGateway();

        Cliente c1 = gateway.insertar("Ana");
        Cliente c2 = gateway.insertar("Luis");

        System.out.println("Clientes actuales:");
        gateway.obtenerTodos().forEach(System.out::println);

        gateway.actualizar(c1.getId(), "Ana María");

        System.out.println("Después de actualizar:");
        gateway.obtenerTodos().forEach(System.out::println);

        gateway.eliminar(c2.getId());

        System.out.println("Después de eliminar:");
        gateway.obtenerTodos().forEach(System.out::println);
    }
}

