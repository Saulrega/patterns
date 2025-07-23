package patterns.creational.builder.product;

public class OrangeJuice implements Item {
    @Override
    public String name() {
        return "Orange Juice";
    }

    @Override
    public float price() {
        return 2.0f;
    }
}
