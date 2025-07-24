package patterns.creational.abstractFactory.example;

public class FastFoodRestaurantFactory implements RestaurantFactory {
    @Override
    public Hamburger createHamburger() {
        return new BeefHamburger();
    }

    @Override
    public Drink createDrink() {
        return new Soda();
    }
}
