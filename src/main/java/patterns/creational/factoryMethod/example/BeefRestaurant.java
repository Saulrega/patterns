package patterns.creational.factoryMethod.example;

public class BeefRestaurant extends Restaurant{
    @Override
    Hamburger createHamburger() {
        return new BeefHamburger();
    }
}
