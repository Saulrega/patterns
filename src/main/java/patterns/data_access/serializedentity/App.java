package patterns.data_access.serializedentity;

public class App {
    public static void main(String[] args) throws Exception {
        Cliente cliente = new Cliente(1, "Juan", "juan@email.com");
        String archivo = "cliente.json";

        ClienteStore.guardar(cliente, archivo);
        System.out.println("Cliente guardado en JSON.");

        Cliente cargado = ClienteStore.leer(archivo);
        System.out.println("Cliente leído desde JSON: " + cargado);
    }
}

