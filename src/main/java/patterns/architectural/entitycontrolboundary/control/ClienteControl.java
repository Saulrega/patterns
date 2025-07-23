package patterns.architectural.entitycontrolboundary.control;

import patterns.architectural.entitycontrolboundary.entity.ClienteEntity;

import java.util.ArrayList;
import java.util.List;

public class ClienteControl {
    private final List<ClienteEntity> clientes = new ArrayList<>();

    public void registrarCliente(String nombre, String correo) {
        ClienteEntity cliente = new ClienteEntity(nombre, correo);
        clientes.add(cliente);
        System.out.println("✅ Cliente registrado: " + cliente);
    }

    public List<ClienteEntity> listarClientes() {
        return clientes;
    }
}
