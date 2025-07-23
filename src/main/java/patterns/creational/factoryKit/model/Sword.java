package patterns.creational.factoryKit.model;

public class Sword implements Weapon {
    @Override
    public void attack() {
        System.out.println("Espadazo limpio.");
    }
}
