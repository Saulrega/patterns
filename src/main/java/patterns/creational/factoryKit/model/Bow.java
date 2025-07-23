package patterns.creational.factoryKit.model;

public class Bow implements Weapon {
    @Override
    public void attack() {
        System.out.println("Flecha al pecho.");
    }
}
