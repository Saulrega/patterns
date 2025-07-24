package patterns.creational.factoryMethod.example;

public class ChickenRestaurant extends Restaurant{

    @Override
    Hamburger createHamburger() {
        return new ChickenHamburger();
    }
}
