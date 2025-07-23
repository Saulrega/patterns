package patterns.creational.abstractfactory.factory;

import patterns.creational.abstractfactory.product.*;

public class WinFactory implements GUIFactory {
    public Boton crearBoton() { return new WinBoton(); }
    public Checkbox crearCheckbox() { return new WinCheckbox(); }
}