package patterns.creational.abstractFactory.example;

public class HealthyRestaurantFactory implements RestaurantFactory {
    @Override
    public Hamburger createHamburger() {
        return new ChickenHamburger();
    }

    @Override
    public Drink createDrink() {
        return new Water();
    }
}
