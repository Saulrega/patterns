package patterns.architectural.nakedobjects;

import patterns.architectural.nakedobjects.model.Cliente;
import patterns.architectural.nakedobjects.ui.ClienteConsoleUI;

public class App {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Lucía", "lucia@oldmail.com");
        ClienteConsoleUI ui = new ClienteConsoleUI();

        ui.render(cliente);
    }
}
