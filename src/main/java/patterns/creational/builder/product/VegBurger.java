package patterns.creational.builder.product;

public class VegBurger implements Item {
    @Override
    public String name() {
        return "Veg Burger";
    }

    @Override
    public float price() {
        return 5.0f;
    }
}
