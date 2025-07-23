package patterns.architectural.layered.ui;

import patterns.architectural.layered.application.ClienteService;

public class ConsolaUI {
    private final ClienteService service;

    public ConsolaUI(ClienteService service) {
        this.service = service;
    }

    public void ejecutar() {
        service.registrar("1", "Ana");
        service.registrar("2", "Luis");

        System.out.println("📋 Clientes registrados:");
        service.listar().forEach(System.out::println);
    }
}
