package patterns.creational.abstractfactory.factory;

import patterns.creational.abstractfactory.product.Boton;
import patterns.creational.abstractfactory.product.Checkbox;

public interface GUIFactory {
    Boton crearBoton();
    Checkbox crearCheckbox();
}