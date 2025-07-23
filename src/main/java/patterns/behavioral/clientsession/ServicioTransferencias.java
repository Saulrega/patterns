package patterns.behavioral.clientsession;

public class ServicioTransferencias {
    public void ejecutarTransaccion() {
        Cliente juan = new Cliente(1, "Juan", 500.0);
        Cliente maria = new Cliente(2, "María", 300.0);

        SesionCliente sesion = new SesionCliente(juan);
        sesion.autenticar("1234");
        sesion.realizarTransferencia(maria, 150.0);

        System.out.println("📊 Estado final:");
        System.out.println(juan);
        System.out.println(maria);
    }
}

