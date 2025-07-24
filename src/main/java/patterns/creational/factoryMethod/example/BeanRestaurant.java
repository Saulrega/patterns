package patterns.creational.factoryMethod.example;

public class BeanRestaurant extends Restaurant{
    @Override
    Hamburger createHamburger() {
        return new BeanHamburger();
    }
}
