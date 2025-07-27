package patterns.structural.bridge.example;

public class MagicSpell implements Ability {

    @Override
    public void use() {
        System.out.println("Lanza un hechizo mágico poderoso");
    }
}
