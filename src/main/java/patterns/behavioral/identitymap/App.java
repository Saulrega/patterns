package patterns.behavioral.identitymap;

public class App {
    public static void main(String[] args) {
        ClienteRepositorio repo = new ClienteRepositorio();

        Cliente a = repo.obtenerCliente(1);
        Cliente b = repo.obtenerCliente(2);
        Cliente a2 = repo.obtenerCliente(1); // debería salir de cache

        System.out.println(a == a2); // true: misma instancia
        System.out.println(a);
        System.out.println(b);
    }
}

