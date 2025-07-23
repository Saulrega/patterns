package patterns.creational.typeobject;

public class App {
    public static void main(String[] args) {
        CharacterClass warrior = new CharacterClass("Guerrero", 150, 30, 20);
        CharacterClass mage = new CharacterClass("Mago", 80, 50, 5);

        GameCharacter aragon = new GameCharacter("Aragon", warrior);
        GameCharacter gandalf = new GameCharacter("Gandalf", mage);

        aragon.printStats();
        gandalf.printStats();
    }
}
