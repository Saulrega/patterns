package patterns.creational.abstractfactory.product;

public class WinCheckbox implements Checkbox {
    public void marcar() {
        System.out.println("🪟 Marcando checkbox estilo Windows");
    }
}