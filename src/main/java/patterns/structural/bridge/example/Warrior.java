package patterns.structural.bridge.example;

public class Warrior extends Character{

    public Warrior(Ability ability) {
        super(ability);
    }

    @Override
    public void performAbility() {
        System.out.println("El guerrero está listo para luchar");
        this.ability.use();
    }
}
