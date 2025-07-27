package patterns.structural.bridge.example;

public class Wizard extends Character{

    public Wizard(Ability ability) {
        super(ability);
    }

    @Override
    void performAbility() {
        System.out.println("El mago prepara su magia");
        this.ability.use();
    }
}
