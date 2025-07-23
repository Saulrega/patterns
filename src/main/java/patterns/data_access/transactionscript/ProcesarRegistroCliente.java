package patterns.data_access.transactionscript;

public class ProcesarRegistroCliente {
    private final ClienteRepository repo;

    public ProcesarRegistroCliente(ClienteRepository repo) {
        this.repo = repo;
    }

    public Cliente ejecutar(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }

        Cliente cliente = repo.guardar(nombre);
        System.out.println("Cliente registrado: " + cliente);
        return cliente;
    }
}

