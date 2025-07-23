package patterns.architectural.nakedobjects.ui;

import patterns.architectural.nakedobjects.model.Cliente;

public class ClienteConsoleUI {
    public void render(Cliente cliente) {
        System.out.println(cliente);

        System.out.println("\n✏️ Modificando desde la UI sin intermediarios:");
        cliente.actualizarNombre("Lucía García");
        cliente.actualizarEmail("lucia@gmail.com");

        System.out.println("\n🧾 Estado actualizado:");
        System.out.println(cliente);
    }
}
