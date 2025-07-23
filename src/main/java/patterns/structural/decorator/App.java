package patterns.structural.decorator;

public class App {
    public static void main(String[] args) {
        Beverage base = new Espresso();
        Beverage compAzucar = new SugarDecorator(base);
        Beverage completo = new MilkDecorator(compAzucar);

        System.out.println(completo.getDescription());
        System.out.println("Precio: $" + completo.getCost());
    }
}
