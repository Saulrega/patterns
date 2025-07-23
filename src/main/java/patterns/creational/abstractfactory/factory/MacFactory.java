package patterns.creational.abstractfactory.factory;

import patterns.creational.abstractfactory.product.*;

public class MacFactory implements GUIFactory {
    public Boton crearBoton() { return new MacBoton(); }
    public Checkbox crearCheckbox() { return new MacCheckbox(); }
}
