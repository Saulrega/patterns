package patterns.data_access.serializedlob;

public class App {
    public static void main(String[] args) throws Exception {
        ClienteRepository repo = new ClienteRepository();

        Cliente cliente = new Cliente("Lucía", "lucia@email.com");
        repo.guardar(1, cliente);

        Cliente cargado = repo.obtener(1);
        System.out.println("Cliente leído desde LOB: " + cargado);
    }
}

