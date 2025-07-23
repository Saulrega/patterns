package patterns.behavioral.clientsession;

public class App {
    public static void main(String[] args) {
        ServicioTransferencias servicio = new ServicioTransferencias();
        servicio.ejecutarTransaccion();
    }
}

