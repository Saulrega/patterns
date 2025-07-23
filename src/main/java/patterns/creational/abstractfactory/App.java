package patterns.creational.abstractfactory;

import patterns.creational.abstractfactory.factory.*;
import patterns.creational.abstractfactory.product.*;

public class App {
    public static void main(String[] args) {
        GUIFactory factory = System.getProperty("os.name").startsWith("Mac")
                ? new MacFactory() : new WinFactory();

        Boton boton = factory.crearBoton();
        Checkbox checkbox = factory.crearCheckbox();

        boton.pintar();
        checkbox.marcar();
    }
}