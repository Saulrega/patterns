package patterns.structural.bridge.example;

public class SwordAttack implements Ability{

    @Override
    public void use() {
        System.out.println("Ataca con espada ferozmente");
    }
}
