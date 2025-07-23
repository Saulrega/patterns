package patterns.architectural.entitycontrolboundary;

import patterns.architectural.entitycontrolboundary.boundary.ClienteBoundary;

public class App {
    public static void main(String[] args) {
        ClienteBoundary ui = new ClienteBoundary();

        ui.registrar("Juan", "juan@email.com");
        ui.registrar("Lucía", "lucia@dominio.com");
        ui.registrar("", "invalido");

        System.out.println("\n📋 Clientes registrados:");
        ui.mostrarClientes();
    }
}
