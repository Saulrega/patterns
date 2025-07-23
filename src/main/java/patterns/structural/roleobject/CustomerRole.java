package patterns.structural.roleobject;

public class CustomerRole implements Role {
    @Override
    public void act() {
        System.out.println("Comprando productos como cliente.");
    }
}
