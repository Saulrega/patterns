package patterns.creational.builder.product;

public class Coke implements Item {
    @Override
    public String name() {
        return "Coke";
    }

    @Override
    public float price() {
        return 1.5f;
    }
}
