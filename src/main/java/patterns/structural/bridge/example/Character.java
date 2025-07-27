package patterns.structural.bridge.example;

abstract class Character {
    protected Ability ability;

    public Character(Ability ability) {
        this.ability = ability;
    }

    public void setAbility(Ability ability) {
        this.ability = ability;
    }

    abstract void performAbility();
}
