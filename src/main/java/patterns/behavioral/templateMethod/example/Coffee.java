package patterns.behavioral.templateMethod.example;

public class Coffee extends HotBeverage{
    @Override
    protected void addMainIngredient() {
        System.out.println("Añadiendo café molido...");
    }

    @Override
    protected void addCondiments() {
        System.out.println("Añadiendo leche y azúcar...");
    }
}
