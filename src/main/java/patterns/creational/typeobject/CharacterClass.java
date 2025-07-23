package patterns.creational.typeobject;

public class CharacterClass {
    private final String name;
    private final int health;
    private final int damage;
    private final int defense;

    public CharacterClass(String name, int health, int damage, int defense) {
        this.name = name;
        this.health = health;
        this.damage = damage;
        this.defense = defense;
    }

    // Getters
    public String getName() { return name; }
    public int getHealth() { return health; }
    public int getDamage() { return damage; }
    public int getDefense() { return defense; }
}
