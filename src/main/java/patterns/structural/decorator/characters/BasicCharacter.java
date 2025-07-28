package patterns.structural.decorator.characters;

public class BasicCharacter implements Character{

    @Override
    public String getDescription() {
        return "Personaje básico";
    }

    @Override
    public Stats getStats() {
        return new Stats(10, 10);
    }
}
