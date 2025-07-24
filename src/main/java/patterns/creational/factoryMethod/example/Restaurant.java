package patterns.creational.factoryMethod.example;

public abstract class Restaurant {

    abstract Hamburger createHamburger();

    public void orderHamburger(){
        Hamburger hamburger = this.createHamburger();
        hamburger.prepare();
    }

}
