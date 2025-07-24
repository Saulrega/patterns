package patterns.creational.factoryMethod.example;

public class BeefHamburger implements Hamburger{

    @Override
    public void prepare() {
        System.out.println("Preparing a beef burger");
    }
}
