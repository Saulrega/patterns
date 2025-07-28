package patterns.structural.decorator.characters;

public class ShieldDecorator extends CharacterDecorator{

    public ShieldDecorator(Character character) {
        super(character);
    }

    @Override
    public String getDescription() {
        return this.character.getDescription() + " \n * con Escudo";
    }

    @Override
    public Stats getStats() {
        Stats stats = this.character.getStats();
        stats.setDefense(stats.getDefense() + 10);
        return stats;
    }
}
