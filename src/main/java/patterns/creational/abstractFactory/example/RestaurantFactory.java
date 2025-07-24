package patterns.creational.abstractFactory.example;

public interface RestaurantFactory {
    Hamburger createHamburger();
    Drink createDrink();
}
