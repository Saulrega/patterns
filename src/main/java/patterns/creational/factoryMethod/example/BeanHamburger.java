package patterns.creational.factoryMethod.example;

public class BeanHamburger implements Hamburger{
    @Override
    public void prepare() {
        System.out.println("Preparing a bean burger");
    }
}
