package patterns.architectural.layered.app;

import patterns.architectural.layered.application.ClienteService;
import patterns.architectural.layered.infrastructure.ClienteRepository;
import patterns.architectural.layered.ui.ConsolaUI;

public class App {
    public static void main(String[] args) {
        var repo = new ClienteRepository();
        var service = new ClienteService(repo);
        var ui = new ConsolaUI(service);

        ui.ejecutar();
    }
}
