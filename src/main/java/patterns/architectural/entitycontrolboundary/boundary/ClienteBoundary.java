package patterns.architectural.entitycontrolboundary.boundary;

import patterns.architectural.entitycontrolboundary.control.ClienteControl;

public class ClienteBoundary {
    private final ClienteControl control = new ClienteControl();

    public void registrar(String nombre, String correo) {
        try {
            control.registrarCliente(nombre, correo);
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    public void mostrarClientes() {
        control.listarClientes().forEach(System.out::println);
    }
}
