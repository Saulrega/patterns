package patterns.creational.abstractFactory.example;

public class BeefHamburger implements Hamburger{
    @Override
    public void prepare() {
        System.out.println("Preparing beef burger");
    }
}
