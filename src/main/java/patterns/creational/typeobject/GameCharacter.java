package patterns.creational.typeobject;

public class GameCharacter {
    private final String name;
    private final CharacterClass characterClass;

    public GameCharacter(String name, CharacterClass characterClass) {
        this.name = name;
        this.characterClass = characterClass;
    }

    public void printStats() {
        System.out.println(name + " es un " + characterClass.getName() +
                " con " + characterClass.getHealth() + " HP, " +
                characterClass.getDamage() + " de daño y " +
                characterClass.getDefense() + " de defensa.");
    }
}
