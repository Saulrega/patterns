package patterns.creational.abstractFactory.example;

public class ChickenHamburger implements Hamburger{

    @Override
    public void prepare() {
        System.out.println("Preparing chicken burger");
    }
}
