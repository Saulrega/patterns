package patterns.creational.factoryKit;

import patterns.creational.factoryKit.factory.WeaponFactory;
import patterns.creational.factoryKit.factory.WeaponType;

import patterns.creational.factoryKit.model.Weapon;
import patterns.creational.factoryKit.model.Bow;
import patterns.creational.factoryKit.model.Sword;
import patterns.creational.factoryKit.model.Axe;


public class App {
    public static void main(String[] args) {
        WeaponFactory factory = new WeaponFactory();

        // Registro dinámico
        factory.register(WeaponType.SWORD, Sword::new);
        factory.register(WeaponType.BOW, Bow::new);
        factory.register(WeaponType.AXE, Axe::new);

        Weapon sword = factory.create(WeaponType.SWORD);
        sword.attack();

        Weapon axe = factory.create(WeaponType.AXE);
        axe.attack();
    }
}
