package patterns.data_access.unitofwork;

public class App {
    public static void main(String[] args) {
        ClienteRepository repo = new ClienteRepository();
        UnitOfWork uow = new UnitOfWork(repo);

        Cliente c1 = repo.crear("Lucía");
        Cliente c2 = repo.crear("Pedro");
        Cliente c3 = repo.crear("Ana");

        uow.registrarNuevo(c1);
        uow.registrarNuevo(c2);
        uow.registrarNuevo(c3);

        c2.setNombre("Pedro Gómez");
        uow.registrarModificado(c2);

        uow.registrarEliminado(c3);

        System.out.println("Comenzando commit...");
        uow.commit();

        System.out.println("Clientes actuales en DB:");
        repo.obtenerTodos().forEach(System.out::println);
    }
}

