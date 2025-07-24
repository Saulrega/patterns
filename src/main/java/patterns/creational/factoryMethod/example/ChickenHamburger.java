package patterns.creational.factoryMethod.example;

public class ChickenHamburger implements Hamburger{

    @Override
    public void prepare() {
        System.out.println("Preparing a chicken burger");
    }
}
