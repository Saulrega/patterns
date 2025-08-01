package patterns.behavioral.templateMethod.example;

public class Tea extends HotBeverage{

    @Override
    protected void addMainIngredient() {
        System.out.println("Añadiendo uan bolsa de té...");
    }

    @Override
    protected void addCondiments() {
        System.out.println("Añadiendo miel y limón...");
    }
}
