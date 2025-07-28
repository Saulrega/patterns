package patterns.structural.decorator.characters;

public class RingDecorator extends CharacterDecorator{

    public RingDecorator(Character character) {
        super(character);
    }

    @Override
    public String getDescription() {
        return this.character.getDescription() + " \n * con Anillo";
    }

    @Override
    public Stats getStats() {
        Stats stats = this.character.getStats();
        stats.setAttack(stats.getAttack() + 3);
        return stats;
    }
}
