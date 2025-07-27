package patterns.structural.bridge.example;

public class AxeAttack implements Ability {

    @Override
    public void use() {
        System.out.println("Ataca con su hacha fuertemente");
    }
}
